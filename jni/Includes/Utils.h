#ifndef UTILS
#define UTILS

#include <jni.h>
#include <unistd.h>
#include <cstdio>
#include <cstring>
#include <string>
#include <cstdlib>
#include "Logger.h"

typedef unsigned long DWORD;
static uintptr_t libBase;

bool isGameLibLoaded = false;

DWORD findLibrary(const char *library) {
    char filename[0xFF] = {0},
            buffer[1024] = {0};
    FILE *fp = NULL;
    DWORD address = 0;

    sprintf(filename, OBFUSCATE("/proc/self/maps"));

    fp = fopen(filename, OBFUSCATE("rt"));
    if (fp == NULL) {
        perror(OBFUSCATE("fopen"));
        goto done;
    }

    while (fgets(buffer, sizeof(buffer), fp)) {
        if (strstr(buffer, library)) {
            address = (DWORD) strtoul(buffer, NULL, 16);
            goto done;
        }
    }

    done:

    if (fp) {
        fclose(fp);
    }

    return address;
}

DWORD getAbsoluteAddress(const char *libraryName, DWORD relativeAddr) {
    libBase = findLibrary(libraryName);
    if (libBase == 0)
        return 0;
    return (reinterpret_cast<DWORD>(libBase + relativeAddr));
}

extern "C" {
JNIEXPORT jboolean JNICALL
Java_meina_ai_modmenu_FloatingModMenuService_isGameLibLoaded(JNIEnv *env, jobject thiz) {
    return isGameLibLoaded;
}
}

bool isLibraryLoaded(const char *libraryName) {
    //isGameLibLoaded = true;
    char line[512] = {0};
    FILE *fp = fopen(OBFUSCATE("/proc/self/maps"), OBFUSCATE("rt"));
    if (fp != NULL) {
        while (fgets(line, sizeof(line), fp)) {
            std::string a = line;
            if (strstr(line, libraryName)) {
                isGameLibLoaded = true;
                return true;
            }
        }
        fclose(fp);
    }
    return false;
}

//Credit: Octowolve
void MakeToast(JNIEnv *env, jobject thiz, const char *text, int length) {
    //Add our toast in here so it wont be easy to change by simply editing the smali and cant
    //be cut out because this method is needed to start the hack (Octowolve is smart)
    jstring jstr = env->NewStringUTF(text); //Edit this text to your desired toast message!
    jclass toast = env->FindClass(OBFUSCATE("android/widget/Toast"));
    jmethodID methodMakeText =
            env->GetStaticMethodID(
                    toast,
                    OBFUSCATE("makeText"),
                    OBFUSCATE(
                            "(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;"));
    if (methodMakeText == NULL) {
        LOGE(OBFUSCATE("toast.makeText not Found"));
        return;
    }
    //The last int is the length on how long the toast should be displayed
    //0 = Short, 1 = Long
    jobject toastobj = env->CallStaticObjectMethod(toast, methodMakeText,
                                                   thiz, jstr, length);

    jmethodID methodShow = env->GetMethodID(toast, OBFUSCATE("show"), OBFUSCATE("()V"));
    if (methodShow == NULL) {
        LOGE(OBFUSCATE("toast.show not Found"));
        return;
    }
    env->CallVoidMethod(toastobj, methodShow);
}

void MyToast(JNIEnv *env, jobject context, const char *text, int length) {
    jclass textViewClass = env->FindClass(OBFUSCATE("android/widget/TextView"));
    jmethodID textViewConstructor = env->GetMethodID(textViewClass, OBFUSCATE("<init>"), OBFUSCATE("(Landroid/content/Context;)V"));
    jmethodID setTextMethod = env->GetMethodID(textViewClass, OBFUSCATE("setText"), OBFUSCATE("(Ljava/lang/CharSequence;)V"));
    jmethodID setPaddingMethod = env->GetMethodID(textViewClass, OBFUSCATE("setPadding"), OBFUSCATE("(IIII)V"));
    jmethodID setTextColorMethod = env->GetMethodID(textViewClass, OBFUSCATE("setTextColor"), OBFUSCATE("(I)V"));
    jmethodID setGravityMethod = env->GetMethodID(textViewClass, OBFUSCATE("setGravity"), OBFUSCATE("(I)V"));
    jmethodID setTextSizeMethod = env->GetMethodID(textViewClass, OBFUSCATE("setTextSize"), OBFUSCATE("(F)V"));
    jmethodID setTypefaceMethod = env->GetMethodID(textViewClass, OBFUSCATE("setTypeface"), OBFUSCATE("(Landroid/graphics/Typeface;I)V"));
    jmethodID setBackgroundDrawableMethod = env->GetMethodID(textViewClass, OBFUSCATE("setBackgroundDrawable"), OBFUSCATE("(Landroid/graphics/drawable/Drawable;)V"));

    jclass gradientDrawableClass = env->FindClass(OBFUSCATE("android/graphics/drawable/GradientDrawable"));
    jmethodID gradientDrawableConstructor = env->GetMethodID(gradientDrawableClass, OBFUSCATE("<init>"), OBFUSCATE("()V"));
    jmethodID setColorMethod = env->GetMethodID(gradientDrawableClass, OBFUSCATE("setColor"), OBFUSCATE("(I)V"));
    jmethodID setCornerRadiusMethod = env->GetMethodID(gradientDrawableClass, OBFUSCATE("setCornerRadius"), OBFUSCATE("(F)V"));

    jclass toastClass = env->FindClass(OBFUSCATE("android/widget/Toast"));
    jmethodID makeTextMethod = env->GetStaticMethodID(toastClass, OBFUSCATE("makeText"), OBFUSCATE("(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;"));
    jmethodID setViewMethod = env->GetMethodID(toastClass, OBFUSCATE("setView"), OBFUSCATE("(Landroid/view/View;)V"));
    jmethodID showMethod = env->GetMethodID(toastClass, OBFUSCATE("show"), OBFUSCATE("()V"));

    // Create and configure the TextView
    jobject textView = env->NewObject(textViewClass, textViewConstructor, context);
    jstring textJString = env->NewStringUTF(text);
    env->CallVoidMethod(textView, setTextMethod, textJString);
    env->CallVoidMethod(textView, setPaddingMethod, 30, 10, 30, 10);  // Padding for top, left, bottom, right
    env->CallVoidMethod(textView, setTextColorMethod, 0xFFFFFFFF);  // White color for text
    env->CallVoidMethod(textView, setGravityMethod, 0x11);  // CENTER_HORIZONTAL and CENTER_VERTICAL
    env->CallVoidMethod(textView, setTextSizeMethod, 16.0f);  // Text size in sp

    // Set bold text style
    jclass typefaceClass = env->FindClass(OBFUSCATE("android/graphics/Typeface"));
    jmethodID defaultFromStyleMethod = env->GetStaticMethodID(typefaceClass, OBFUSCATE("defaultFromStyle"), OBFUSCATE("(I)Landroid/graphics/Typeface;"));
    jobject boldTypeface = env->CallStaticObjectMethod(typefaceClass, defaultFromStyleMethod, 1); // Typeface.BOLD
    env->CallVoidMethod(textView, setTypefaceMethod, boldTypeface, 1);
    env->DeleteLocalRef(boldTypeface);

    // Create and configure the GradientDrawable (background)
    jobject gradientDrawable = env->NewObject(gradientDrawableClass, gradientDrawableConstructor);
    env->CallVoidMethod(gradientDrawable, setColorMethod, 0xFF1A1A1A);  // Black color background
    env->CallVoidMethod(gradientDrawable, setCornerRadiusMethod, 10.0f);  // Rounded corners

    // Set the background drawable of the TextView
    env->CallVoidMethod(textView, setBackgroundDrawableMethod, gradientDrawable);

    // Create and show the toast
    jobject toast = env->CallStaticObjectMethod(toastClass, makeTextMethod, context, textJString, length);
    env->CallVoidMethod(toast, setViewMethod, textView);
    env->CallVoidMethod(toast, showMethod);

    // Release local references
    env->DeleteLocalRef(textJString);
    env->DeleteLocalRef(textView);
    env->DeleteLocalRef(gradientDrawable);
}

uintptr_t string2Offset(const char *c) {
    int base = 16;
    // See if this function catches all possibilities.
    // If it doesn't, the function would have to be amended
    // whenever you add a combination of architecture and
    // compiler that is not yet addressed.
    static_assert(sizeof(uintptr_t) == sizeof(unsigned long)
                  || sizeof(uintptr_t) == sizeof(unsigned long long),
                  "Please add string to handle conversion for this architecture.");

    // Now choose the correct function ...
    if (sizeof(uintptr_t) == sizeof(unsigned long)) {
        return strtoul(c, nullptr, base);
    }

    // All other options exhausted, sizeof(uintptr_t) == sizeof(unsigned long long))
    return strtoull(c, nullptr, base);
}

namespace Toast {
    inline const int LENGTH_LONG = 1;
    inline const int LENGTH_SHORT = 0;
}

#endif
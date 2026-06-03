#ifndef PoisonModzEsp_H
#define PoisonModzEsp_H

#include <jni.h>
#include <map>

enum class Anchor {
    TOP_LEFT,
    TOP_CENTER,
    TOP_RIGHT,

    CENTER_LEFT,
    CENTER,
    CENTER_RIGHT,

    BOTTOM_LEFT,
    BOTTOM_CENTER,
    BOTTOM_RIGHT
};

class PoisonModzEsp {
private:
    JNIEnv *_env;
    jobject _cvsView;
    jobject _cvs;

    std::map<Anchor, int> stackCount;

public:
    PoisonModzEsp() {
        _env = nullptr;
        _cvsView = nullptr;
        _cvs = nullptr;
    }

    PoisonModzEsp(JNIEnv *env, jobject cvsView, jobject cvs) {
        _env = env;
        _cvsView = cvsView;
        _cvs = cvs;
        stackCount.clear();
    }

    bool isValid() const {
        return (_env && _cvsView && _cvs);
    }

    int getWidth() const {
        if (!isValid()) return 0;
        jclass cls = _env->GetObjectClass(_cvs);
        jmethodID m = _env->GetMethodID(cls, "getWidth", "()I");
        return _env->CallIntMethod(_cvs, m);
    }

    int getHeight() const {
        if (!isValid()) return 0;
        jclass cls = _env->GetObjectClass(_cvs);
        jmethodID m = _env->GetMethodID(cls, "getHeight", "()I");
        return _env->CallIntMethod(_cvs, m);
    }

    void DrawText(Color color,
                  const char *txt,
                  Anchor anchor,
                  float size,
                  bool outline = false,
                  bool rainbow = false,
                  int opacity = 255,
                  float rainbowSpeed = 2.0f) {

        if (!isValid()) return;

        int width = getWidth();
        int height = getHeight();

        float density = 3.0f;
        float margin = 5.0f * density;

        int align = 1;
        float x = 0.f;
        float y = 0.f;

        int stackIndex = stackCount[anchor]++;
        float lineGap = 3.0f * density;
        float verticalOffset = stackIndex * (size + lineGap);
        float baselineDescent = size * 0.2f;

        switch (anchor) {

            case Anchor::TOP_LEFT:
                align = 0;
                x = margin;
                y = margin + size + verticalOffset;
                break;

            case Anchor::TOP_CENTER:
                align = 1;
                x = width / 2.0f;
                y = margin + size + verticalOffset;
                break;

            case Anchor::TOP_RIGHT:
                align = 2;
                x = width - margin;
                y = margin + size + verticalOffset;
                break;

            case Anchor::CENTER_LEFT:
                align = 0;
                x = margin;
                y = (height / 2.0f) + verticalOffset;
                break;

            case Anchor::CENTER:
                align = 1;
                x = width / 2.0f;
                y = (height / 2.0f) + verticalOffset;
                break;

            case Anchor::CENTER_RIGHT:
                align = 2;
                x = width - margin;
                y = (height / 2.0f) + verticalOffset;
                break;

            case Anchor::BOTTOM_LEFT:
                align = 0;
                x = margin;
                y = height - margin - verticalOffset - baselineDescent;
                break;

            case Anchor::BOTTOM_CENTER:
                align = 1;
                x = width / 2.0f;
                y = height - margin - verticalOffset - baselineDescent;
                break;

            case Anchor::BOTTOM_RIGHT:
                align = 2;
                x = width - margin;
                y = height - margin - verticalOffset - baselineDescent;
                break;
        }

        jclass cls = _env->GetObjectClass(_cvsView);

        jmethodID drawText = _env->GetMethodID(
                cls,
                "DrawText",
                "(Landroid/graphics/Canvas;IIIILjava/lang/String;FFFIZZIF)V"
        );

        if (!drawText) return;

        jstring jTxt = _env->NewStringUTF(txt);

        _env->CallVoidMethod(_cvsView, drawText,
                _cvs,
                (int)color.a,
                (int)color.r,
                (int)color.g,
                (int)color.b,
                jTxt,
                x,
                y,
                size,
                align,
                outline,
                rainbow,
                opacity,
                rainbowSpeed
        );

        _env->DeleteLocalRef(jTxt);
    }
};

#endif
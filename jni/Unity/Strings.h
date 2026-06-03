monoString* CreateIl2cppString(const char *str){
    auto handle = dlopen("libil2cpp.so", RTLD_LAZY);
    if(!handle){
        LOGE(OBFUSCATE("Error Opening Lib: %s"), dlerror());
        return nullptr;
    }
    
    typedef monoString* (*il2cpp_string_new_t)(const char*);
    il2cpp_string_new_t il2cpp_string_new = (il2cpp_string_new_t)dlsym(handle, OBFUSCATE("il2cpp_string_new"));
    
    if(!il2cpp_string_new){
        LOGE(OBFUSCATE("Could not find il2cpp_string_new symbol!"));
        return nullptr;
    }
    
    return il2cpp_string_new(str);
}
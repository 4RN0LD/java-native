#include <jni.h>
#include <iostream>
#include "com_arnoldnorabuena_App.h"

JNIEXPORT void JNICALL Java_com_arnoldnorabuena_App_saludar(JNIEnv*, jobject) {
    std::cout << "¡Hola desde C++ con JNI y Maven!" << std::endl;
}
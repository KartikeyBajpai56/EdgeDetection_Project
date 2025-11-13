#include <jni.h>
#include <vector>
#include "edge_detect.h"

extern "C"
JNIEXPORT jbyteArray JNICALL
Java_com_example_edgedetect_MainActivity_processFrameJNI(
        JNIEnv *env, jobject thiz, jbyteArray frameData) {

    jsize length = env->GetArrayLength(frameData);
    jbyte* data = env->GetByteArrayElements(frameData, nullptr);

    std::vector<unsigned char> inputVec((unsigned char*)data, (unsigned char*)data + length);
    std::vector<unsigned char> outputVec;

    applyCanny(inputVec, outputVec);

    jbyteArray result = env->NewByteArray(outputVec.size());
    env->SetByteArrayRegion(result, 0, outputVec.size(), (jbyte*)outputVec.data());

    env->ReleaseByteArrayElements(frameData, data, JNI_ABORT);
    return result;
}

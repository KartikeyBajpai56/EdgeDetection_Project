cmake_minimum_required(VERSION 3.4.1)
project("edgedetect")

add_library( native-lib SHARED
             native-lib.cpp
             edge_detect.cpp )

find_library( log-lib log )

# If you have OpenCV built for Android, point to it here. Example:
# set(OpenCV_DIR ${CMAKE_SOURCE_DIR}/../opencv/sdk/native/jni)
# find_package(OpenCV REQUIRED)
# target_include_directories(native-lib PRIVATE ${OpenCV_INCLUDE_DIRS})
# target_link_libraries(native-lib ${OpenCV_LIBS} ${log-lib})

target_link_libraries( native-lib ${log-lib} )

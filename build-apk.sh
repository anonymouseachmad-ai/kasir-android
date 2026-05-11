#!/bin/bash
# Build APK Script for Kasir Android

echo "================================"
echo "Kasir Android - Build APK Script"
echo "================================"
echo ""

# Check if gradlew exists
if [ ! -f "gradlew" ]; then
    echo "❌ gradlew not found! Make sure you're in the project root directory."
    exit 1
fi

# Make gradlew executable
chmod +x gradlew

echo "📦 Building APK..."
echo ""

# Build debug APK
./gradlew assembleDebug

if [ $? -eq 0 ]; then
    echo ""
    echo "✅ Build successful!"
    echo ""
    echo "📁 APK location:"
    echo "   app/build/outputs/apk/debug/app-debug.apk"
    echo ""
    echo "📱 To install on your Android device:"
    echo "   1. Connect your device via USB"
    echo "   2. Enable USB Debugging on your device"
    echo "   3. Run: adb install app/build/outputs/apk/debug/app-debug.apk"
    echo ""
else
    echo ""
    echo "❌ Build failed! Please check the error messages above."
    exit 1
fi

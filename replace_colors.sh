#!/bin/bash

FILE="app/src/main/java/com/example/MainActivity.kt"

# Replace color names
sed -i 's/DeepNavyVariant/SurfaceLight/g' $FILE
sed -i 's/DeepNavy/BgLight/g' $FILE
sed -i 's/White/TextMain/g' $FILE
sed -i 's/Slate400/TextSecondary/g' $FILE
sed -i 's/Slate500/TextMuted/g' $FILE
sed -i 's/Slate700/BorderDark/g' $FILE
sed -i 's/Slate800/BorderLight/g' $FILE
sed -i 's/Slate900/SurfaceVariant/g' $FILE
sed -i 's/Color(0xFF020617)/SurfaceVariant/g' $FILE

# Fix specific contrast issues
# Gold button with BgLight text -> TextMain text
sed -i 's/contentColor = BgLight/contentColor = TextMain/g' $FILE


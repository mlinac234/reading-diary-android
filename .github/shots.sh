set -e
adb shell settings put global sysui_demo_allowed 1
D="adb shell am broadcast -a com.android.systemui.demo -e command"
$D enter; $D clock -e hhmm 1200; $D notifications -e visible false
$D battery -e level 100 -e plugged false; $D network -e wifi show -e level 4 -e mobile hide
./gradlew connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=com.example.dnevnikcitanja.ReadmeScreenshots
mkdir -p shots
for f in login books book statistics challenge; do adb pull /data/local/tmp/$f.png shots/$f.png; done

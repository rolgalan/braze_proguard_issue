# This reproduces Braze Android sdk issue #84

See https://github.com/braze-inc/braze-android-sdk/issues/84

## Problem 

Since AGP 9.0.0 the flag `android.r8.optimizedResourceShrinking` is true by default ([see changelog]([url](https://developer.android.com/build/releases/agp-9-0-0-release-notes))).

If `isMinifyEnabled` and `isShrinkResources` are enabled (which is true for most mature Android projects), this causes R8 to strip out some custom res/values that Braze requires to operate (such as the api key). These keys are defined by the customers in the host repo and consumed by Braze SDK in a way that prevents R8 to identify their usage.

This is a very dangerous behavior as it completely breaks Braze in production due inability to fetch the api key at runtime. Latest AGP 9.x comes with that flag enabled by default, so this might be missed by any team bumping it.

## Reproduction

1. Run the app with the Release variant.
2. Check the logs, the following screenshot is displayed with error `nable to read the Braze API key from the res/values/braze.xml file or from runtime configuration via BrazeConfig`

<img width="1459" height="405" alt="Screenshot 2026-03-13 at 09 26 32" src="https://github.com/user-attachments/assets/469a9ea5-09a8-4da4-b367-dc37d7cd7377" />

### Expected behaviour
Since this project uses a fake api key and fake endpoint, the correct behavoiur should be for Braze to properly read the declared values in braze.xml. In this case the following error log would be a correct expected outcome:  `Failed request to [https://YOUR_BRAZE_SDK_ENDPOINT/api/v3/data]`

## Resolution

This project also contains a resolution for the client side with a keep.xml file. This has been reverted for the purpose of immediate reproduction of the error. [Check the contents in this commit]([url](https://github.com/rolgalan/braze_proguard_issue/commit/a220697110199e4acf7f86698cbf5049b5742463)).

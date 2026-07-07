package com.mint.beatmonitor.ui.punch;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u001e\u0010\u0014\u001a\u00020\u00152\u0014\u0010\u0016\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0012\u0004\u0012\u00020\u00150\u0017H\u0002J\u0010\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0011H\u0002J\u0012\u0010\u001b\u001a\u00020\u00152\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0014J\u0010\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020 H\u0014J\b\u0010!\u001a\u00020\u0015H\u0014J\b\u0010\"\u001a\u00020\u0015H\u0014J\b\u0010#\u001a\u00020\u0015H\u0002J\u0010\u0010$\u001a\u00020\u00152\u0006\u0010%\u001a\u00020&H\u0002J\u0010\u0010\'\u001a\u00020\u00152\u0006\u0010(\u001a\u00020)H\u0002J\b\u0010*\u001a\u00020\u0015H\u0002J\b\u0010+\u001a\u00020\u0015H\u0002J\b\u0010,\u001a\u00020\u0015H\u0002J\b\u0010-\u001a\u00020\u0015H\u0002J\u0018\u0010.\u001a\u00020\u00152\u0006\u0010/\u001a\u00020\u00112\u0006\u00100\u001a\u00020\u0011H\u0002J\b\u00101\u001a\u00020\u0015H\u0002J\b\u00102\u001a\u00020\u0015H\u0002J\b\u00103\u001a\u00020\u0015H\u0002J\b\u00104\u001a\u00020\u0015H\u0002J\b\u00105\u001a\u00020\u0015H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u00066"}, d2 = {"Lcom/mint/beatmonitor/ui/punch/PunchActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lcom/mint/beatmonitor/databinding/ActivityPunchBinding;", "imageCapture", "Landroidx/camera/core/ImageCapture;", "modalOpen", "", "nfcAdapter", "Landroid/nfc/NfcAdapter;", "nfcDispatchEnabled", "nfcPendingIntent", "Landroid/app/PendingIntent;", "permissionsLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "", "", "viewModel", "Lcom/mint/beatmonitor/ui/punch/PunchViewModel;", "captureSelfie", "", "onDone", "Lkotlin/Function1;", "Ljava/io/File;", "hasPermission", "permission", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onNewIntent", "intent", "Landroid/content/Intent;", "onPause", "onResume", "playBeep", "renderLocation", "ui", "Lcom/mint/beatmonitor/ui/punch/LocationUi;", "renderPunchState", "state", "Lcom/mint/beatmonitor/ui/punch/PunchState;", "requestNeededPermissions", "setupClickListeners", "setupNfc", "setupObservers", "showNfcDialog", "title", "message", "showSelfieThumb", "startCamera", "updateNfcDispatch", "vibrateError", "vibrateSuccess", "app_debug"})
public final class PunchActivity extends androidx.appcompat.app.AppCompatActivity {
    private com.mint.beatmonitor.databinding.ActivityPunchBinding binding;
    private com.mint.beatmonitor.ui.punch.PunchViewModel viewModel;
    @org.jetbrains.annotations.Nullable()
    private android.nfc.NfcAdapter nfcAdapter;
    private android.app.PendingIntent nfcPendingIntent;
    @org.jetbrains.annotations.Nullable()
    private androidx.camera.core.ImageCapture imageCapture;
    private boolean nfcDispatchEnabled = false;
    private boolean modalOpen = false;
    @org.jetbrains.annotations.NotNull()
    private final androidx.activity.result.ActivityResultLauncher<java.lang.String[]> permissionsLauncher = null;
    
    public PunchActivity() {
        super();
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void requestNeededPermissions() {
    }
    
    private final boolean hasPermission(java.lang.String permission) {
        return false;
    }
    
    private final void startCamera() {
    }
    
    /**
     * Capture the selfie at the moment "Check in" is pressed — the officer is
     * looking at the screen. Compressed off the main thread; null on failure
     * so the check-in still proceeds (photo is optional server-side).
     */
    private final void captureSelfie(kotlin.jvm.functions.Function1<? super java.io.File, kotlin.Unit> onDone) {
    }
    
    private final void setupNfc() {
    }
    
    private final void updateNfcDispatch() {
    }
    
    @java.lang.Override()
    protected void onResume() {
    }
    
    @java.lang.Override()
    protected void onPause() {
    }
    
    @java.lang.Override()
    protected void onNewIntent(@org.jetbrains.annotations.NotNull()
    android.content.Intent intent) {
    }
    
    private final void setupObservers() {
    }
    
    private final void renderLocation(com.mint.beatmonitor.ui.punch.LocationUi ui) {
    }
    
    private final void renderPunchState(com.mint.beatmonitor.ui.punch.PunchState state) {
    }
    
    private final void showSelfieThumb() {
    }
    
    private final void setupClickListeners() {
    }
    
    private final void vibrateSuccess() {
    }
    
    private final void vibrateError() {
    }
    
    private final void playBeep() {
    }
    
    private final void showNfcDialog(java.lang.String title, java.lang.String message) {
    }
}
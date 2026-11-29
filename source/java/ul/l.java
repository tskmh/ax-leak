package ul;

import android.telecom.Connection;
import android.telecom.DisconnectCause;
import com.github.luben.zstd.BuildConfig;
import com.roblox.protocols.calling.CallingHandler;
import org.jetbrains.annotations.NotNull;
import p001kotlin.Metadata;
import p001kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\tJ\u000f\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\tJ\u000f\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\tJ\r\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\tJ\u0015\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0013¨\u0006\u0014"}, d2 = {"Lul/l;", "Landroid/telecom/Connection;", BuildConfig.FLAVOR, "callId", "callerName", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", BuildConfig.FLAVOR, "onShowIncomingCallUi", "()V", "onAnswer", "onReject", "onDisconnect", "onAbort", "a", BuildConfig.FLAVOR, "cause", "b", "(I)V", "Ljava/lang/String;", "NativeShell_googleProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class l extends Connection {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final String callId;

    public l(@NotNull String callId, @NotNull String callerName) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(callerName, "callerName");
        this.callId = callId;
        setConnectionProperties(128);
        setAudioModeIsVoip(true);
        setAddress(com.roblox.protocols.calling.a.f9728a.b(callId), 1);
        setCallerDisplayName(callerName, 1);
        setRinging();
    }

    public final void a() {
        if (getState() == 4 || getState() == 6) {
            return;
        }
        setActive();
    }

    public final void b(int cause) {
        if (getState() == 6) {
            return;
        }
        setDisconnected(new DisconnectCause(cause));
        destroy();
        com.roblox.protocols.calling.a.f9728a.e(this.callId, this);
    }

    @Override // android.telecom.Connection
    public void onAbort() {
        b(4);
        CallingHandler.INSTANCE.onTelecomRefused$NativeShell_googleProdRelease(this.callId);
    }

    @Override // android.telecom.Connection
    public void onAnswer() {
        CallingHandler.INSTANCE.answerCall$NativeShell_googleProdRelease(this.callId);
    }

    @Override // android.telecom.Connection
    public void onDisconnect() {
        CallingHandler.INSTANCE.declineCall$NativeShell_googleProdRelease(this.callId);
        b(2);
    }

    @Override // android.telecom.Connection
    public void onReject() {
        CallingHandler.INSTANCE.declineCall$NativeShell_googleProdRelease(this.callId);
        b(6);
    }

    @Override // android.telecom.Connection
    public void onShowIncomingCallUi() {
        CallingHandler.INSTANCE.showRing$NativeShell_googleProdRelease(this.callId);
    }
}

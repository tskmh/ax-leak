package ul;

import android.graphics.Bitmap;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001kotlin.Metadata;
import p001kotlin.jvm.internal.DefaultConstructorMarker;
import p001kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ul.a, reason: from toString */
/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b(\b\u0080\b\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b\u0017\u0010\u0018Jz\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u0011HÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010 \u001a\u00020\u00162\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\"\u001a\u0004\b#\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u001eR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010%\u001a\u0004\b(\u0010\u001eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b#\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b,\u0010\"\u001a\u0004\b-\u0010\u001cR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b*\u00101\u001a\u0004\b2\u00103R\u0017\u0010\u000e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b4\u0010%\u001a\u0004\b4\u0010\u001eR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b&\u00105\u001a\u0004\b,\u00106R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b/\u00107\u001a\u0004\b'\u00108R\u0011\u0010;\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b9\u0010:R\u0011\u0010=\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b<\u0010:¨\u0006>"}, d2 = {"Lul/a;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "callId", BuildConfig.FLAVOR, "notificationId", "record", BuildConfig.FLAVOR, "callerUserId", "callerName", "Lul/j;", "phase", "Lul/n0;", "ringStage", "endCause", "Landroid/graphics/Bitmap;", "callerAvatar", "Lul/e;", "avatarLoad", "<init>", "(Ljava/lang/String;IILjava/lang/Long;Ljava/lang/String;Lul/j;Lul/n0;ILandroid/graphics/Bitmap;Lul/e;)V", "stage", BuildConfig.FLAVOR, "m", "(Lul/n0;)Z", "a", "(Ljava/lang/String;IILjava/lang/Long;Ljava/lang/String;Lul/j;Lul/n0;ILandroid/graphics/Bitmap;Lul/e;)Lul/a;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "b", "I", "i", "c", "k", "Ljava/lang/Long;", "g", "()Ljava/lang/Long;", "e", "f", "Lul/j;", "j", "()Lul/j;", "Lul/n0;", "getRingStage", "()Lul/n0;", "h", "Landroid/graphics/Bitmap;", "()Landroid/graphics/Bitmap;", "Lul/e;", "()Lul/e;", "l", "()Z", "isAlerting", "n", "isOver", "NativeShell_googleProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ActiveCall {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @NotNull
    public final String callId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final int notificationId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    public final int record;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    @Nullable
    public final Long callerUserId;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    @Nullable
    public final String callerName;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    @NotNull
    public final j phase;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    @NotNull
    public final n0 ringStage;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    public final int endCause;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    @Nullable
    public final Bitmap callerAvatar;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    @NotNull
    public final e avatarLoad;

    public ActiveCall(@NotNull String callId, int i10, int i11, @Nullable Long l10, @Nullable String str, @NotNull j phase, @NotNull n0 ringStage, int i12, @Nullable Bitmap bitmap, @NotNull e avatarLoad) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(phase, "phase");
        Intrinsics.checkNotNullParameter(ringStage, "ringStage");
        Intrinsics.checkNotNullParameter(avatarLoad, "avatarLoad");
        this.callId = callId;
        this.notificationId = i10;
        this.record = i11;
        this.callerUserId = l10;
        this.callerName = str;
        this.phase = phase;
        this.ringStage = ringStage;
        this.endCause = i12;
        this.callerAvatar = bitmap;
        this.avatarLoad = avatarLoad;
    }

    public static /* synthetic */ ActiveCall b(ActiveCall activeCall, String str, int i10, int i11, Long l10, String str2, j jVar, n0 n0Var, int i12, Bitmap bitmap, e eVar, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            str = activeCall.callId;
        }
        if ((i13 & 2) != 0) {
            i10 = activeCall.notificationId;
        }
        if ((i13 & 4) != 0) {
            i11 = activeCall.record;
        }
        if ((i13 & 8) != 0) {
            l10 = activeCall.callerUserId;
        }
        if ((i13 & 16) != 0) {
            str2 = activeCall.callerName;
        }
        if ((i13 & 32) != 0) {
            jVar = activeCall.phase;
        }
        if ((i13 & 64) != 0) {
            n0Var = activeCall.ringStage;
        }
        if ((i13 & 128) != 0) {
            i12 = activeCall.endCause;
        }
        if ((i13 & 256) != 0) {
            bitmap = activeCall.callerAvatar;
        }
        if ((i13 & 512) != 0) {
            eVar = activeCall.avatarLoad;
        }
        Bitmap bitmap2 = bitmap;
        e eVar2 = eVar;
        n0 n0Var2 = n0Var;
        int i14 = i12;
        String str3 = str2;
        j jVar2 = jVar;
        return activeCall.a(str, i10, i11, l10, str3, jVar2, n0Var2, i14, bitmap2, eVar2);
    }

    @NotNull
    public final ActiveCall a(@NotNull String callId, int notificationId, int record, @Nullable Long callerUserId, @Nullable String callerName, @NotNull j phase, @NotNull n0 ringStage, int endCause, @Nullable Bitmap callerAvatar, @NotNull e avatarLoad) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(phase, "phase");
        Intrinsics.checkNotNullParameter(ringStage, "ringStage");
        Intrinsics.checkNotNullParameter(avatarLoad, "avatarLoad");
        return new ActiveCall(callId, notificationId, record, callerUserId, callerName, phase, ringStage, endCause, callerAvatar, avatarLoad);
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final e getAvatarLoad() {
        return this.avatarLoad;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getCallId() {
        return this.callId;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final Bitmap getCallerAvatar() {
        return this.callerAvatar;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActiveCall)) {
            return false;
        }
        ActiveCall activeCall = (ActiveCall) other;
        return Intrinsics.c(this.callId, activeCall.callId) && this.notificationId == activeCall.notificationId && this.record == activeCall.record && Intrinsics.c(this.callerUserId, activeCall.callerUserId) && Intrinsics.c(this.callerName, activeCall.callerName) && this.phase == activeCall.phase && this.ringStage == activeCall.ringStage && this.endCause == activeCall.endCause && Intrinsics.c(this.callerAvatar, activeCall.callerAvatar) && this.avatarLoad == activeCall.avatarLoad;
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getCallerName() {
        return this.callerName;
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final Long getCallerUserId() {
        return this.callerUserId;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final int getEndCause() {
        return this.endCause;
    }

    public int hashCode() {
        int iHashCode = ((((this.callId.hashCode() * 31) + Integer.hashCode(this.notificationId)) * 31) + Integer.hashCode(this.record)) * 31;
        Long l10 = this.callerUserId;
        int iHashCode2 = (iHashCode + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str = this.callerName;
        int iHashCode3 = (((((((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.phase.hashCode()) * 31) + this.ringStage.hashCode()) * 31) + Integer.hashCode(this.endCause)) * 31;
        Bitmap bitmap = this.callerAvatar;
        return ((iHashCode3 + (bitmap != null ? bitmap.hashCode() : 0)) * 31) + this.avatarLoad.hashCode();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final int getNotificationId() {
        return this.notificationId;
    }

    @NotNull
    /* JADX INFO: renamed from: j, reason: from getter */
    public final j getPhase() {
        return this.phase;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final int getRecord() {
        return this.record;
    }

    public final boolean l() {
        return m(n0.ALERTING);
    }

    public final boolean m(@NotNull n0 stage) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        return this.phase == j.RINGING && this.ringStage == stage;
    }

    public final boolean n() {
        j jVar = this.phase;
        return jVar == j.MISSED || jVar == j.ENDED;
    }

    @NotNull
    public String toString() {
        return "ActiveCall(callId=" + this.callId + ", notificationId=" + this.notificationId + ", record=" + this.record + ", callerUserId=" + this.callerUserId + ", callerName=" + this.callerName + ", phase=" + this.phase + ", ringStage=" + this.ringStage + ", endCause=" + this.endCause + ", callerAvatar=" + this.callerAvatar + ", avatarLoad=" + this.avatarLoad + ")";
    }

    public /* synthetic */ ActiveCall(String str, int i10, int i11, Long l10, String str2, j jVar, n0 n0Var, int i12, Bitmap bitmap, e eVar, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i10, i11, (i13 & 8) != 0 ? null : l10, (i13 & 16) != 0 ? null : str2, (i13 & 32) != 0 ? j.RINGING : jVar, (i13 & 64) != 0 ? n0.WAITING_FOR_TURN : n0Var, (i13 & 128) != 0 ? 0 : i12, (i13 & 256) != 0 ? null : bitmap, (i13 & 512) != 0 ? e.NOT_STARTED : eVar);
    }
}

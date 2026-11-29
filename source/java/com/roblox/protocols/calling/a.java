package com.roblox.protocols.calling;

import android.content.ComponentName;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.telecom.Connection;
import android.telecom.DisconnectCause;
import android.telecom.PhoneAccount;
import android.telecom.PhoneAccountHandle;
import android.telecom.TelecomManager;
import androidx.core.app.NotificationCompat;
import com.github.luben.zstd.BuildConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import ok.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001kotlin.Metadata;
import p001kotlin.Unit;
import p001kotlin.jvm.internal.Intrinsics;
import ul.ActiveCall;
import ul.d;
import ul.j;
import ul.l;
import ul.m;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002!\u0011B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001aH\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b#\u0010$R\u0018\u0010'\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010&R \u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020)0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010*R\u0016\u0010.\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010-¨\u0006/"}, d2 = {"Lcom/roblox/protocols/calling/a;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "h", "(Landroid/content/Context;)V", "Lul/a;", NotificationCompat.CATEGORY_CALL, "Lcom/roblox/protocols/calling/a$a;", "g", "(Landroid/content/Context;Lul/a;)Lcom/roblox/protocols/calling/a$a;", BuildConfig.FLAVOR, "callId", "Landroid/net/Uri;", "b", "(Ljava/lang/String;)Landroid/net/Uri;", "Landroid/os/Bundle;", "extras", "Landroid/telecom/Connection;", "c", "(Landroid/os/Bundle;)Landroid/telecom/Connection;", "f", "(Landroid/os/Bundle;)V", "Lul/l;", "connection", "e", "(Ljava/lang/String;Lul/l;)V", BuildConfig.FLAVOR, "d", "(Ljava/lang/String;)Z", "a", "(Ljava/lang/String;)V", "i", "(Lul/a;)V", "Landroid/telecom/PhoneAccountHandle;", "Landroid/telecom/PhoneAccountHandle;", "accountHandle", BuildConfig.FLAVOR, "Lcom/roblox/protocols/calling/a$b;", "Ljava/util/Map;", "placements", BuildConfig.FLAVOR, "I", "lastPlacementId", "NativeShell_googleProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public static volatile PhoneAccountHandle accountHandle;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static int lastPlacementId;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f9728a = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Map<String, b> placements = new LinkedHashMap();

    /* JADX INFO: renamed from: com.roblox.protocols.calling.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/roblox/protocols/calling/a$a;", BuildConfig.FLAVOR, "<init>", "(Ljava/lang/String;I)V", "a", "b", "c", "NativeShell_googleProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum EnumC0160a {
        WAITING,
        REFUSED,
        UNAVAILABLE;


        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final /* synthetic */ hu.a f9734e = hu.b.a(a());
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR$\u0010\u000f\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u000b\u001a\u0004\b\u0006\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/roblox/protocols/calling/a$b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "placementId", "<init>", "(I)V", "a", "I", "b", "()I", "Lul/l;", "Lul/l;", "()Lul/l;", "c", "(Lul/l;)V", "connection", "NativeShell_googleProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        public final int placementId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @Nullable
        public l connection;

        public b(int i10) {
            this.placementId = i10;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final l getConnection() {
            return this.connection;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getPlacementId() {
            return this.placementId;
        }

        public final void c(@Nullable l lVar) {
            this.connection = lVar;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f9736a;

        static {
            int[] iArr = new int[j.values().length];
            try {
                iArr[j.RINGING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[j.ONGOING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[j.MISSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[j.ENDED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f9736a = iArr;
        }
    }

    public final void a(@NotNull String callId) {
        l connection;
        Intrinsics.checkNotNullParameter(callId, "callId");
        b bVarRemove = placements.remove(callId);
        if (bVarRemove == null || (connection = bVarRemove.getConnection()) == null) {
            return;
        }
        connection.b(4);
    }

    @NotNull
    public final Uri b(@NotNull String callId) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        Uri uriFromParts = Uri.fromParts("sip", callId + "@roblox", null);
        Intrinsics.checkNotNullExpressionValue(uriFromParts, "fromParts(...)");
        return uriFromParts;
    }

    @NotNull
    public final Connection c(@NotNull Bundle extras) {
        b bVar;
        Intrinsics.checkNotNullParameter(extras, "extras");
        String string = extras.getString("com.roblox.protocols.calling.CALL_ID");
        b bVar2 = null;
        if (string != null && (bVar = placements.get(string)) != null && bVar.getPlacementId() == extras.getInt("com.roblox.protocols.calling.PLACEMENT_ID") && bVar.getConnection() == null) {
            bVar2 = bVar;
        }
        if (string == null || bVar2 == null) {
            Connection connectionCreateFailedConnection = Connection.createFailedConnection(new DisconnectCause(4));
            Intrinsics.checkNotNullExpressionValue(connectionCreateFailedConnection, "createFailedConnection(...)");
            return connectionCreateFailedConnection;
        }
        String string2 = extras.getString("com.roblox.protocols.calling.CALLER_NAME");
        if (string2 == null) {
            string2 = BuildConfig.FLAVOR;
        }
        l lVar = new l(string, string2);
        bVar2.c(lVar);
        ActiveCall activeCallH = d.f33530a.h(string);
        if (activeCallH != null) {
            f9728a.i(activeCallH);
        }
        return lVar;
    }

    public final boolean d(@NotNull String callId) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        b bVar = placements.get(callId);
        return (bVar != null ? bVar.getConnection() : null) != null;
    }

    public final void e(@NotNull String callId, @NotNull l connection) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(connection, "connection");
        Map<String, b> map = placements;
        b bVar = map.get(callId);
        if ((bVar != null ? bVar.getConnection() : null) == connection) {
            map.remove(callId);
        }
    }

    public final void f(@NotNull Bundle extras) {
        Map<String, b> map;
        b bVar;
        Intrinsics.checkNotNullParameter(extras, "extras");
        String string = extras.getString("com.roblox.protocols.calling.CALL_ID");
        if (string == null || (bVar = (map = placements).get(string)) == null || bVar.getPlacementId() != extras.getInt("com.roblox.protocols.calling.PLACEMENT_ID")) {
            return;
        }
        map.remove(string);
        CallingHandler.INSTANCE.onTelecomRefused$NativeShell_googleProdRelease(string);
    }

    @NotNull
    public final EnumC0160a g(@NotNull Context context, @NotNull ActiveCall call) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(call, "call");
        PhoneAccountHandle phoneAccountHandle = accountHandle;
        if (phoneAccountHandle == null) {
            return EnumC0160a.UNAVAILABLE;
        }
        Object systemService = context.getSystemService("telecom");
        TelecomManager telecomManager = systemService instanceof TelecomManager ? (TelecomManager) systemService : null;
        if (telecomManager == null) {
            return EnumC0160a.UNAVAILABLE;
        }
        int i10 = lastPlacementId + 1;
        lastPlacementId = i10;
        Bundle bundle = new Bundle();
        bundle.putParcelable("android.telecom.extra.INCOMING_CALL_ADDRESS", f9728a.b(call.getCallId()));
        Bundle bundle2 = new Bundle();
        bundle2.putString("com.roblox.protocols.calling.CALL_ID", call.getCallId());
        bundle2.putString("com.roblox.protocols.calling.CALLER_NAME", ul.b.a(context, call.getCallerName()));
        bundle2.putInt("com.roblox.protocols.calling.PLACEMENT_ID", i10);
        Unit unit = Unit.f21539a;
        bundle.putBundle("android.telecom.extra.INCOMING_CALL_EXTRAS", bundle2);
        try {
            if (telecomManager.isIncomingCallPermitted(phoneAccountHandle)) {
                telecomManager.addNewIncomingCall(phoneAccountHandle, bundle);
                placements.put(call.getCallId(), new b(i10));
                return EnumC0160a.WAITING;
            }
            q.k("CallingTelecom", "incoming call not permitted by Telecom for " + call.getCallId());
            return EnumC0160a.REFUSED;
        } catch (RuntimeException e10) {
            q.k("CallingTelecom", "Telecom unusable for " + call.getCallId() + " (missing MANAGE_OWN_CALLS?): " + e10.getMessage());
            return EnumC0160a.UNAVAILABLE;
        }
    }

    public final void h(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (accountHandle != null) {
            return;
        }
        Object systemService = context.getSystemService("telecom");
        TelecomManager telecomManager = systemService instanceof TelecomManager ? (TelecomManager) systemService : null;
        if (telecomManager == null) {
            return;
        }
        PhoneAccountHandle phoneAccountHandle = new PhoneAccountHandle(new ComponentName(context, (Class<?>) m.class), "roblox_calling");
        try {
            telecomManager.registerPhoneAccount(PhoneAccount.builder(phoneAccountHandle, "Roblox").setCapabilities(2048).addSupportedUriScheme("sip").build());
            accountHandle = phoneAccountHandle;
        } catch (Exception e10) {
            q.k("CallingTelecom", "registerPhoneAccount failed; calls will be app-managed: " + e10.getMessage());
        }
    }

    public final void i(@NotNull ActiveCall call) {
        l connection;
        l connection2;
        Intrinsics.checkNotNullParameter(call, "call");
        int i10 = c.f9736a[call.getPhase().ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                b bVar = placements.get(call.getCallId());
                if (bVar == null || (connection = bVar.getConnection()) == null) {
                    return;
                }
                connection.a();
                return;
            }
            if (i10 != 3 && i10 != 4) {
                throw new zt.l();
            }
            b bVarRemove = placements.remove(call.getCallId());
            if (bVarRemove == null || (connection2 = bVarRemove.getConnection()) == null) {
                return;
            }
            connection2.b(call.getEndCause());
        }
    }
}

package fj;

import android.R;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.p000lifecycle.InterfaceC0798r;
import bh.b1;
import bh.f0;
import bh.f2;
import bh.h0;
import bh.k0;
import bh.l0;
import bh.m0;
import bh.n0;
import bh.p0;
import bh.r0;
import com.roblox.client.NotificationStreamActivity;
import com.roblox.engine.jni.NativeGLInterface;
import com.roblox.platform.util.DeviceUtils;
import f4.q;
import f4.v;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f16157a;
    public v b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public lk.c f16158c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f16159d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f16160e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public MenuItem f16161f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TextView f16162g;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            d.this.e();
        }
    }

    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f16164a;

        static {
            int[] iArr = new int[cm.a.values().length];
            f16164a = iArr;
            try {
                iArr[cm.a.LIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16164a[cm.a.DARK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public d(q qVar) {
        this(qVar, new lk.f());
    }

    public final int a() {
        if (b.f16164a[this.f16158c.getTheme().ordinal()] != 1) {
            return this.f16160e;
        }
        return -1;
    }

    public final int b() {
        return b.f16164a[this.f16158c.getTheme().ordinal()] != 1 ? m0.f4115k : m0.f4116l;
    }

    public final int c() {
        return b.f16164a[this.f16158c.getTheme().ordinal()] != 1 ? m0.f4127w : m0.f4128x;
    }

    public MenuItem d(Menu menu, MenuInflater menuInflater) {
        menuInflater.inflate(p0.f4216a, menu);
        MenuItem menuItemFindItem = menu.findItem(n0.f4133a);
        this.f16161f = menuItemFindItem;
        View actionView = menuItemFindItem.getActionView();
        ImageView imageView = (ImageView) actionView.findViewById(n0.Y);
        TextView textView = (TextView) actionView.findViewById(n0.Z);
        this.f16162g = textView;
        h(textView, this.f16159d);
        imageView.setOnClickListener(new a());
        imageView.setImageResource(c());
        this.f16162g.setBackgroundResource(b());
        this.f16162g.setTextColor(a());
        return this.f16161f;
    }

    public void e() {
        f(null);
    }

    public void f(InterfaceC0798r interfaceC0798r) {
        if (this.b == null) {
            return;
        }
        nk.c.c().s(0);
        this.f16159d = 0;
        TextView textView = this.f16162g;
        if (textView != null) {
            textView.setVisibility(8);
        }
        cl.g.d().g().clearStreamUnread().L(new el.a());
        if (!b1.p0()) {
            i(interfaceC0798r);
            return;
        }
        Intent intent = new Intent(this.b, (Class<?>) NotificationStreamActivity.class);
        if (interfaceC0798r != null) {
            intent.putExtra("SEND_DATA_MODEL_FOCUS_EVENTS_EXTRA", true);
        }
        this.b.startActivityForResult(intent, 20110);
        if (NativeGLInterface.nativeUserGameSettingsGetReducedMotion()) {
            this.b.overridePendingTransition(0, 0);
        } else {
            this.b.overridePendingTransition(h0.b, R.anim.fade_out);
        }
    }

    public final void g(int i10) {
        this.f16159d = i10;
        h((TextView) this.f16161f.getActionView().findViewById(n0.Z), this.f16159d);
    }

    public final void h(TextView textView, int i10) {
        if (i10 <= 0) {
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        if (i10 > 99) {
            textView.setText(textView.getContext().getString(r0.Q));
        } else {
            textView.setText(yi.e.a(i10));
        }
    }

    public final void i(InterfaceC0798r interfaceC0798r) {
        Point screenSize = DeviceUtils.getScreenSize(this.b);
        int dimensionPixelSize = this.b.getResources().getDimensionPixelSize(l0.f4100c);
        int dimensionPixelSize2 = this.b.getResources().getDimensionPixelSize(l0.b);
        int iE = (int) f2.e(this.b, 80);
        int iE2 = (int) f2.e(this.b, 420);
        int i10 = ((screenSize.y - dimensionPixelSize2) - dimensionPixelSize) - iE;
        int iE3 = (int) f2.e(this.b, 15);
        f0 f0Var = new f0();
        f0Var.r2(2, 0);
        Bundle bundle = new Bundle();
        bundle.putInt("dialogWidth", iE2);
        bundle.putInt("dialogHeight", i10);
        bundle.putInt("dialogGravity", 53);
        bundle.putInt("dialogOffsetY", dimensionPixelSize);
        bundle.putInt("dialogOffsetX", iE3);
        bundle.putString("DEFAULT_URL", b1.y0());
        f0Var.O1(bundle);
        if (interfaceC0798r != null) {
            f0Var.a().a(interfaceC0798r);
        }
        f0Var.t2(this.b.l1(), "NOTIFICATION_STREAM_TAG");
    }

    public void j() {
        q qVarN0 = this.b.l1().n0("NOTIFICATION_STREAM_TAG");
        if (qVarN0 != null && qVarN0.x0()) {
            nk.c.c().s(0);
        }
        g(nk.c.c().e());
    }

    public d(q qVar, lk.c cVar) {
        this.f16157a = "NOTIFICATION_STREAM_TAG";
        this.f16159d = -1;
        v vVarP = qVar.p();
        this.b = vVarP;
        this.f16158c = cVar;
        Resources resources = vVarP.getResources();
        this.f16160e = resources != null ? resources.getColor(k0.f4090i) : -12303292;
    }
}

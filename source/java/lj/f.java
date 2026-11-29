package lj;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import bh.u;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class f extends lj.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f22302a;

    public class a extends kj.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f22303a;

        public a(String str) {
            this.f22303a = str;
        }

        @Override // kj.a, android.database.AbstractCursor, android.database.Cursor
        public String[] getColumnNames() {
            return new String[]{"dev_rpc_ip_port_override"};
        }

        @Override // kj.a, android.database.AbstractCursor, android.database.Cursor
        public String getString(int i10) {
            return this.f22303a;
        }
    }

    public f(Context context) {
        this.f22302a = context;
    }

    @Override // lj.i
    public Cursor a(Uri uri) {
        return new a(u.b(this.f22302a));
    }

    @Override // lj.i
    public ph.a b(i.a aVar) {
        if (aVar == i.a.GET) {
            return ph.a.GetDevRpcIpAndPort;
        }
        return null;
    }
}

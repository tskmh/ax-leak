package p3;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
public abstract class c extends a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f28778i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f28779j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public LayoutInflater f28780k;

    @Deprecated
    public c(Context context, int i10, Cursor cursor, boolean z10) {
        super(context, cursor, z10);
        this.f28779j = i10;
        this.f28778i = i10;
        this.f28780k = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // p3.a
    public View f(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f28780k.inflate(this.f28779j, viewGroup, false);
    }

    @Override // p3.a
    public View g(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f28780k.inflate(this.f28778i, viewGroup, false);
    }
}

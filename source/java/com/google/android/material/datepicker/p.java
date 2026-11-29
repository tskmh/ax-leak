package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.o0;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class p extends RecyclerView.h<b> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final com.google.android.material.datepicker.a f7839d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d<?> f7840e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f7841f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i.m f7842g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f7843h;

    public class a implements AdapterView.OnItemClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MaterialCalendarGridView f7844a;

        public a(MaterialCalendarGridView materialCalendarGridView) {
            this.f7844a = materialCalendarGridView;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
            if (this.f7844a.getAdapter().r(i10)) {
                p.this.f7842g.a(this.f7844a.getAdapter().getItem(i10).longValue());
            }
        }
    }

    public static class b extends RecyclerView.g0 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final TextView f7845u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final MaterialCalendarGridView f7846v;

        public b(@NonNull LinearLayout linearLayout, boolean z10) {
            super(linearLayout);
            TextView textView = (TextView) linearLayout.findViewById(jc.f.f20424w);
            this.f7845u = textView;
            o0.n0(textView, true);
            this.f7846v = (MaterialCalendarGridView) linearLayout.findViewById(jc.f.f20420s);
            if (z10) {
                return;
            }
            textView.setVisibility(8);
        }
    }

    public p(@NonNull Context context, d<?> dVar, @NonNull com.google.android.material.datepicker.a aVar, g gVar, i.m mVar) {
        n nVarR = aVar.r();
        n nVarN = aVar.n();
        n nVarQ = aVar.q();
        if (nVarR.compareTo(nVarQ) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (nVarQ.compareTo(nVarN) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        this.f7843h = (o.f7832g * i.q2(context)) + (k.J2(context) ? i.q2(context) : 0);
        this.f7839d = aVar;
        this.f7840e = dVar;
        this.f7841f = gVar;
        this.f7842g = mVar;
        A(true);
    }

    @NonNull
    public n D(int i10) {
        return this.f7839d.r().w(i10);
    }

    @NonNull
    public CharSequence E(int i10) {
        return D(i10).u();
    }

    public int F(@NonNull n nVar) {
        return this.f7839d.r().x(nVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public void r(@NonNull b bVar, int i10) {
        n nVarW = this.f7839d.r().w(i10);
        bVar.f7845u.setText(nVarW.u());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) bVar.f7846v.findViewById(jc.f.f20420s);
        if (materialCalendarGridView.getAdapter() == null || !nVarW.equals(materialCalendarGridView.getAdapter().f7834a)) {
            o oVar = new o(nVarW, this.f7840e, this.f7839d, this.f7841f);
            materialCalendarGridView.setNumColumns(nVarW.f7828d);
            materialCalendarGridView.setAdapter((ListAdapter) oVar);
        } else {
            materialCalendarGridView.invalidate();
            materialCalendarGridView.getAdapter().q(materialCalendarGridView);
        }
        materialCalendarGridView.setOnItemClickListener(new a(materialCalendarGridView));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    @NonNull
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public b t(@NonNull ViewGroup viewGroup, int i10) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(jc.h.f20445q, viewGroup, false);
        if (!k.J2(viewGroup.getContext())) {
            return new b(linearLayout, false);
        }
        linearLayout.setLayoutParams(new RecyclerView.r(-1, this.f7843h));
        return new b(linearLayout, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int e() {
        return this.f7839d.p();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public long f(int i10) {
        return this.f7839d.r().w(i10).v();
    }
}

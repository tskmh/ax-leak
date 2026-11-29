package com.roblox.client.startup;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import bh.r0;
import ok.q;

/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes2.dex */
public class d {

    public interface a {
        void a();
    }

    public static /* synthetic */ void b(a aVar, DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        aVar.a();
    }

    public void c(Context context, final a aVar) {
        q.h("LeaveAppHelper", "show: Leave-App dialog");
        new AlertDialog.Builder(context).setMessage(r0.f4236e).setPositiveButton(r0.f4233d, new DialogInterface.OnClickListener() { // from class: ik.p0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                com.roblox.client.startup.d.b(aVar, dialogInterface, i10);
            }
        }).setNegativeButton(r0.f4275r, new DialogInterface.OnClickListener() { // from class: ik.q0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                dialogInterface.dismiss();
            }
        }).setCancelable(true).create().show();
    }
}

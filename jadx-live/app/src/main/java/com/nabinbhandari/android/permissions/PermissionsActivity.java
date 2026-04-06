package com.nabinbhandari.android.permissions;

import android.R;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.nabinbhandari.android.permissions.a;
import java.util.ArrayList;
import s4.b;
import s4.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
@TargetApi(23)
public class PermissionsActivity extends Activity {
    public static s4.a n;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ArrayList f1700j;
    public ArrayList k;
    public ArrayList l;
    public a.C0153a m;

    public static String[] b(ArrayList arrayList) {
        int size = arrayList.size();
        String[] strArr = new String[size];
        for (int i10 = 0; i10 < size; i10++) {
            strArr[i10] = (String) arrayList.get(i10);
        }
        return strArr;
    }

    public final void a() {
        s4.a aVar = n;
        finish();
        if (aVar != null) {
            aVar.a(getApplicationContext(), this.k);
        }
    }

    @Override // android.app.Activity
    public final void finish() {
        n = null;
        super.finish();
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i10, int i11, Intent intent) {
        if (i10 == 6739 && n != null) {
            a.a(this, b(this.f1700j), null, this.m, n);
        }
        super.finish();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setFinishOnTouchOutside(false);
        Intent intent = getIntent();
        if (intent == null || !intent.hasExtra("permissions")) {
            finish();
            return;
        }
        getWindow().setStatusBarColor(0);
        this.f1700j = (ArrayList) intent.getSerializableExtra("permissions");
        a.C0153a c0153a = (a.C0153a) intent.getSerializableExtra("options");
        this.m = c0153a;
        if (c0153a == null) {
            this.m = new a.C0153a();
        }
        this.k = new ArrayList();
        this.l = new ArrayList();
        ArrayList arrayList = this.f1700j;
        int size = arrayList.size();
        boolean z10 = true;
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            String str = (String) obj;
            if (checkSelfPermission(str) != 0) {
                this.k.add(str);
                if (shouldShowRequestPermissionRationale(str)) {
                    z10 = false;
                } else {
                    this.l.add(str);
                }
            }
        }
        if (this.k.isEmpty()) {
            s4.a aVar = n;
            finish();
            if (aVar != null) {
                aVar.b();
                return;
            }
            return;
        }
        String stringExtra = intent.getStringExtra("rationale");
        if (z10 || TextUtils.isEmpty(stringExtra)) {
            a.b("No rationale.");
            requestPermissions(b(this.k), 6937);
        } else {
            a.b("Show rationale.");
            b bVar = new b(this, 0);
            new AlertDialog.Builder(this).setTitle(this.m.f1701j).setMessage(stringExtra).setPositiveButton(R.string.ok, bVar).setNegativeButton(R.string.cancel, bVar).setOnCancelListener(new c(this, 0)).create().show();
        }
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        if (iArr.length == 0) {
            a();
            return;
        }
        this.k.clear();
        int i11 = 0;
        for (int i12 = 0; i12 < iArr.length; i12++) {
            if (iArr[i12] != 0) {
                this.k.add(strArr[i12]);
            }
        }
        if (this.k.size() == 0) {
            a.b("Just allowed.");
            s4.a aVar = n;
            finish();
            if (aVar != null) {
                aVar.b();
                return;
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = this.k;
        int size = arrayList4.size();
        int i13 = 0;
        while (i13 < size) {
            Object obj = arrayList4.get(i13);
            i13++;
            String str = (String) obj;
            if (shouldShowRequestPermissionRationale(str)) {
                arrayList3.add(str);
            } else {
                arrayList.add(str);
                if (!this.l.contains(str)) {
                    arrayList2.add(str);
                }
            }
        }
        if (arrayList2.size() > 0) {
            s4.a aVar2 = n;
            finish();
            if (aVar2 != null) {
                Context applicationContext = getApplicationContext();
                ArrayList arrayList5 = this.k;
                StringBuilder sb = new StringBuilder("Just set not to ask again:");
                int size2 = arrayList2.size();
                while (i11 < size2) {
                    Object obj2 = arrayList2.get(i11);
                    i11++;
                    sb.append(" ");
                    sb.append((String) obj2);
                }
                a.b(sb.toString());
                aVar2.a(applicationContext, arrayList5);
                return;
            }
            return;
        }
        if (arrayList3.size() > 0) {
            a();
            return;
        }
        if (n == null) {
            finish();
            return;
        }
        getApplicationContext();
        StringBuilder sb2 = new StringBuilder("Set not to ask again:");
        int size3 = arrayList.size();
        while (i11 < size3) {
            Object obj3 = arrayList.get(i11);
            i11++;
            sb2.append(" ");
            sb2.append((String) obj3);
        }
        a.b(sb2.toString());
        this.m.getClass();
        a.b("Ask to go to settings.");
        AlertDialog.Builder title = new AlertDialog.Builder(this).setTitle(this.m.k);
        this.m.getClass();
        AlertDialog.Builder message = title.setMessage("Required permission(s) have been set not to ask again! Please provide them from settings.");
        this.m.getClass();
        message.setPositiveButton("Settings", new b(this, 2)).setNegativeButton(R.string.cancel, new b(this, 1)).setOnCancelListener(new c(this, 1)).create().show();
    }
}

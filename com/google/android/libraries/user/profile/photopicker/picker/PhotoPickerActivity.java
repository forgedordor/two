package com.google.android.libraries.user.profile.photopicker.picker;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.Menu;
import com.google.android.apps.messaging.R;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.dsuy;
import defpackage.dsva;
import defpackage.dsvb;
import defpackage.dswb;
import defpackage.dtaa;
import defpackage.eddq;
import defpackage.edhd;
import defpackage.edhm;
import defpackage.edly;
import defpackage.edmg;
import defpackage.edmj;
import defpackage.edml;
import defpackage.edmz;
import defpackage.eduq;
import defpackage.edus;
import defpackage.eduu;
import defpackage.edux;
import defpackage.eduz;
import defpackage.ejud;
import defpackage.ejwi;
import defpackage.ejwl;
import defpackage.ekrd;
import defpackage.ekrg;
import defpackage.eooq;
import defpackage.eooz;
import defpackage.eork;
import defpackage.eosc;
import defpackage.exwf;
import defpackage.eygj;
import defpackage.eygk;
import defpackage.fbgs;
import defpackage.fbgv;
import defpackage.fcsu;
import java.util.concurrent.Callable;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class PhotoPickerActivity extends edus implements eygk, edux {
    private static final ekrg w = ekrg.c("com/google/android/libraries/user/profile/photopicker/picker/PhotoPickerActivity");
    public eduq o;
    public fcsu p;
    public dswb q;
    public dsva r;
    public fcsu s;
    public edmz t;
    public dsvb u;
    public eygj v;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.edux
    public final eduu E() {
        return (eduu) this.p.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eygk
    public final eygj ab() {
        return this.v;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a1  */
    @Override // defpackage.eg, defpackage.abi, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final void onActivityResult(int i, int i2, Intent intent) {
        ejwi ejwiVarJ;
        super.onActivityResult(i, i2, intent);
        ekrg ekrgVar = w;
        ((ekrd) ((ekrd) ekrgVar.e()).h("com/google/android/libraries/user/profile/photopicker/picker/PhotoPickerActivity", "onActivityResult", 93, "PhotoPickerActivity.java")).r("onActivityResult with requestCode: %d", i);
        if (i2 == -1 && i == 10000) {
            ((ekrd) ((ekrd) ekrgVar.e()).h("com/google/android/libraries/user/profile/photopicker/picker/PhotoPickerActivity", "onActivityResult", 100, "PhotoPickerActivity.java")).q("onActivityResult for REQUEST_IMAGE_EDIT");
            final Uri data = intent.getData();
            if (data != null) {
                this.t.a = intent.getBooleanExtra("WAS_FRAME_SELECTED", false);
                int i3 = this.t.c;
                if (fbgv.m()) {
                    long longExtra = intent.getLongExtra("IMAGE_ID", -1L);
                    ejwiVarJ = longExtra != -1 ? ejwi.j(Long.valueOf(longExtra)) : ejud.a;
                }
                final edly edlyVar = new edly(i3, ejwiVarJ);
                final edmj edmjVar = (edmj) this.s.b();
                int i4 = 1;
                if (edmjVar.g.compareAndSet(false, true)) {
                    edhd edhdVar = (edhd) edmjVar.j;
                    if (edhdVar.b == 4) {
                        ejwi ejwiVar = edhdVar.a;
                        if (ejwiVar.g()) {
                            edmjVar.c(edhm.e((edml) ejwiVar.c()));
                        } else {
                            edmjVar.c(edhm.h());
                        }
                        edmjVar.e(exwf.OBAKE_MDI_WRITE_PHOTO);
                        edmjVar.i.c(exwf.OBAKE_MDI_UPDATE_PERSON_PHOTO_ME);
                        Callable callable = new Callable() { // from class: edmb
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                Bitmap bitmapA = edmjVar.e.a(data);
                                evqs evqsVar = evqs.b;
                                evqr evqrVar = new evqr();
                                bitmapA.compress(Bitmap.CompressFormat.PNG, 100, evqrVar);
                                return evqrVar.b().I();
                            }
                        };
                        eosc eoscVar = edmjVar.c;
                        eork.r(eooq.g(eork.m(callable, eoscVar), new eooz() { // from class: edmc
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.eooz
                            public final ListenableFuture a(Object obj) {
                                edmj edmjVar2 = edmjVar;
                                byte[] bArr = (byte[]) obj;
                                if (!fbgv.m()) {
                                    return edmjVar2.d.i(bArr);
                                }
                                edmm edmmVar = edlyVar;
                                dvdf dvdfVar = edmjVar2.d;
                                eudh eudhVar = (eudh) eudi.a.createBuilder();
                                edly edlyVar2 = (edly) edmmVar;
                                int i5 = edlyVar2.b - 1;
                                if (i5 == 6 || i5 == 7) {
                                    eudb eudbVar = (eudb) eudc.a.createBuilder();
                                    exdq exdqVar = exdq.a;
                                    eudbVar.copyOnWrite();
                                    eudc eudcVar = (eudc) eudbVar.instance;
                                    exdqVar.getClass();
                                    eudcVar.c = exdqVar;
                                    eudcVar.b = 2;
                                    eudhVar.copyOnWrite();
                                    eudi eudiVar = (eudi) eudhVar.instance;
                                    eudc eudcVar2 = (eudc) eudbVar.build();
                                    eudcVar2.getClass();
                                    eudiVar.e = eudcVar2;
                                    eudiVar.b |= 1;
                                } else if (i5 == 8) {
                                    eudb eudbVar2 = (eudb) eudc.a.createBuilder();
                                    exdk exdkVar = exdk.a;
                                    eudbVar2.copyOnWrite();
                                    eudc eudcVar3 = (eudc) eudbVar2.instance;
                                    exdkVar.getClass();
                                    eudcVar3.c = exdkVar;
                                    eudcVar3.b = 1;
                                    eudhVar.copyOnWrite();
                                    eudi eudiVar2 = (eudi) eudhVar.instance;
                                    eudc eudcVar4 = (eudc) eudbVar2.build();
                                    eudcVar4.getClass();
                                    eudiVar2.e = eudcVar4;
                                    eudiVar2.b |= 1;
                                } else if (i5 == 14) {
                                    exdl exdlVar = (exdl) exdm.a.createBuilder();
                                    ejwi ejwiVar2 = edlyVar2.a;
                                    if (ejwiVar2.g()) {
                                        long jLongValue = ((Long) ejwiVar2.c()).longValue();
                                        exdlVar.copyOnWrite();
                                        exdm exdmVar = (exdm) exdlVar.instance;
                                        exdmVar.b |= 1;
                                        exdmVar.c = jLongValue;
                                    }
                                    eudb eudbVar3 = (eudb) eudc.a.createBuilder();
                                    eudbVar3.copyOnWrite();
                                    eudc eudcVar5 = (eudc) eudbVar3.instance;
                                    exdm exdmVar2 = (exdm) exdlVar.build();
                                    exdmVar2.getClass();
                                    eudcVar5.c = exdmVar2;
                                    eudcVar5.b = 3;
                                    eudhVar.copyOnWrite();
                                    eudi eudiVar3 = (eudi) eudhVar.instance;
                                    eudc eudcVar6 = (eudc) eudbVar3.build();
                                    eudcVar6.getClass();
                                    eudiVar3.e = eudcVar6;
                                    eudiVar3.b |= 1;
                                }
                                return dvdfVar.f(bArr, (eudi) eudhVar.build());
                            }
                        }, eoscVar), new edmg(edmjVar), eoscVar);
                        ((ekrd) ((ekrd) ekrgVar.e()).h("com/google/android/libraries/user/profile/photopicker/picker/PhotoPickerActivity", "onActivityResult", 109, "PhotoPickerActivity.java")).q("onActivityResult - profile photo updated, launching UpdateFragment");
                        ((eduu) this.p.b()).a();
                    }
                }
                if (fbgs.d()) {
                    edmz edmzVar = this.t;
                    int intExtra = intent.getIntExtra("COLOR_CUSTOMIZATION_TYPE", 0);
                    if (intExtra == 1) {
                        i4 = 2;
                    } else if (intExtra == 2) {
                        i4 = 3;
                    }
                    edmzVar.b = i4;
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.edus, defpackage.eg, defpackage.abi, defpackage.hl, android.app.Activity
    public final void onCreate(Bundle bundle) {
        eddq.a(this);
        eduz.a(this);
        super.onCreate(bundle);
        if (fbgv.a.get().E()) {
            ejwl.b(this.o.a(), "invalid intent params");
        } else if (!this.o.a()) {
            finish();
            return;
        }
        dsuy dsuyVarA = this.q.b.a(89757);
        dsuyVarA.g(this.u);
        dsuyVarA.g(dtaa.b());
        dsuyVarA.f(this.r);
        dsuyVarA.d(this);
        ((eduu) this.p.b()).n();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.photo_picker_common_menu, menu);
        return true;
    }
}

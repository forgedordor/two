package com.google.android.libraries.internal.growth.growthkit.internal.debug;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.google.android.libraries.internal.growth.growthkit.internal.debug.TestingToolsBroadcastReceiver;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.drzg;
import defpackage.drzl;
import defpackage.dskf;
import defpackage.dski;
import defpackage.dskj;
import defpackage.dskm;
import defpackage.dsqa;
import defpackage.dsso;
import defpackage.dxgg;
import defpackage.dxgk;
import defpackage.dxha;
import defpackage.dxkg;
import defpackage.dxlc;
import defpackage.dxne;
import defpackage.dxnm;
import defpackage.dxno;
import defpackage.dxnr;
import defpackage.dxvi;
import defpackage.eifp;
import defpackage.eiid;
import defpackage.ejud;
import defpackage.ejvr;
import defpackage.ejwi;
import defpackage.ejwt;
import defpackage.ejwy;
import defpackage.ekgp;
import defpackage.eksl;
import defpackage.eksp;
import defpackage.eooq;
import defpackage.eooy;
import defpackage.eoqg;
import defpackage.eoqt;
import defpackage.eorg;
import defpackage.eork;
import defpackage.eosc;
import defpackage.ethk;
import defpackage.etly;
import defpackage.etna;
import defpackage.etni;
import defpackage.etnj;
import defpackage.evsn;
import defpackage.eygg;
import defpackage.fbck;
import defpackage.fbdp;
import defpackage.fcsu;
import defpackage.fcyi;
import defpackage.fdjz;
import defpackage.fdxs;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class TestingToolsBroadcastReceiver extends BroadcastReceiver {
    public static final eksp a = eksp.c("GnpSdk");
    public dxgg b;
    public dski c;
    public dxgg d;
    public dskf e;
    public dskm f;
    public drzl g;
    public eosc h;
    public eygg i;
    public dxgk j;
    public eosc k;
    public Context l;
    public ListenableFuture m;
    public Map n;
    public Map o;
    public dxgg p;
    public ejwi q;
    public fcsu r;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void b(BroadcastReceiver.PendingResult pendingResult, int i) {
        pendingResult.setResultCode(i);
        pendingResult.finish();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final ListenableFuture c(ethk ethkVar) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(eooq.f(this.m, new ejvr() { // from class: dscf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                ((SharedPreferences) obj).edit().putString("SYNC_LANGUAGE", dsbe.a(this.a.l)).apply();
                return null;
            }
        }, this.h));
        Map map = this.n;
        etnj etnjVar = ethkVar.f;
        if (etnjVar == null) {
            etnjVar = etnj.a;
        }
        etni etniVarB = etni.b(etnjVar.e);
        if (etniVarB == null) {
            etniVarB = etni.UITYPE_NONE;
        }
        fcsu fcsuVar = (fcsu) map.get(etniVarB);
        if (fcsuVar != null) {
            dsqa dsqaVar = (dsqa) fcsuVar.b();
            etnj etnjVar2 = ethkVar.f;
            if (etnjVar2 == null) {
                etnjVar2 = etnj.a;
            }
            arrayList.addAll(dsqaVar.a(etnjVar2.c == 2 ? (etly) etnjVar2.d : etly.a));
            dsqa dsqaVar2 = (dsqa) fcsuVar.b();
            etnj etnjVar3 = ethkVar.f;
            if (etnjVar3 == null) {
                etnjVar3 = etnj.a;
            }
            etly etlyVar = (etnjVar3.c == 6 ? (etna) etnjVar3.d : etna.a).d;
            if (etlyVar == null) {
                etlyVar = etly.a;
            }
            arrayList.addAll(dsqaVar2.a(etlyVar));
        }
        return eork.e(arrayList);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r5v7, resolved type: V */
    /* JADX WARN: Multi-variable type inference failed */
    public final dxnr a(dxvi dxviVar, dxha dxhaVar) {
        ejwi ejwiVar;
        try {
            Object obj = ((ejwt) this.q).a;
            dxhaVar.getClass();
            ejwiVar = (ejwi) fdxs.b(((dxno) obj).b, fcyi.a, fdjz.a, new dxnm((dxno) obj, dxviVar, dxhaVar, null)).get();
        } catch (InterruptedException | RuntimeException | ExecutionException unused) {
            ejwiVar = ejud.a;
        }
        dxne dxneVar = new dxne();
        dxneVar.b(0);
        dxneVar.a = "";
        return (dxnr) ejwiVar.e(dxneVar.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:53:0x010a  */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onReceive(Context context, Intent intent) {
        char c;
        char c2;
        if (intent == null || intent.getAction() == null) {
            ((eksl) ((eksl) a.i()).h("com/google/android/libraries/internal/growth/growthkit/internal/debug/TestingToolsBroadcastReceiver", "onReceive", 141, "TestingToolsBroadcastReceiver.java")).q("Intent or Intent.action is null");
            return;
        }
        final String action = intent.getAction();
        eksp ekspVar = a;
        ((eksl) ekspVar.o().h("com/google/android/libraries/internal/growth/growthkit/internal/debug/TestingToolsBroadcastReceiver", "onReceive", 146, "TestingToolsBroadcastReceiver.java")).t("Received TestingToolsBroadcastReceiver with action [%s].", action);
        try {
            ((drzg) ((fcsu) dxkg.a(context).fK().get(TestingToolsBroadcastReceiver.class)).b()).a(this);
            ListenableFuture listenableFutureI = eork.i(false);
            eifp eifpVarA = this.j.a("TestingToolsBroadcastReceiver");
            try {
                if (fbck.b()) {
                    final BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
                    switch (action.hashCode()) {
                        case -984653766:
                            c = action.equals("com.google.android.libraries.internal.growth.growthkit.CLEAR_COUNTERS") ? (char) 6 : (char) 65535;
                            c2 = 3;
                            break;
                        case -981080074:
                            if (action.equals("com.google.android.libraries.internal.growth.growthkit.CLEAR_EVAL_RESULTS")) {
                                c = '\t';
                            }
                            c2 = 3;
                            break;
                        case -147885911:
                            if (action.equals("com.google.android.libraries.internal.growth.growthkit.FETCH_EVAL_RESULTS")) {
                                c = '\b';
                            }
                            c2 = 3;
                            break;
                        case -140035475:
                            if (action.equals("com.google.android.libraries.internal.growth.growthkit.FETCH_COUNTERS")) {
                                c = '\n';
                            }
                            c2 = 3;
                            break;
                        case 424896455:
                            if (action.equals("com.google.android.libraries.internal.growth.growthkit.DELETE_PROMOS")) {
                                c = 1;
                            }
                            c2 = 3;
                            break;
                        case 565136958:
                            if (action.equals("com.google.android.libraries.internal.growth.growthkit.ACTION_DELETE_ALL_PROMOS")) {
                                c = 2;
                            }
                            c2 = 3;
                            break;
                        case 593764134:
                            if (action.equals("com.google.android.libraries.internal.growth.growthkit.FETCH_PROMOTIONS")) {
                                c = 7;
                            }
                            c2 = 3;
                            break;
                        case 729328716:
                            if (action.equals("com.google.android.libraries.internal.growth.growthkit.SYNC")) {
                                c2 = 3;
                                c = 5;
                                break;
                            }
                            c2 = 3;
                            break;
                        case 1366117509:
                            if (action.equals("com.google.android.libraries.internal.growth.growthkit.GET_REGISTRATION_STATE")) {
                                c = 11;
                            }
                            c2 = 3;
                            break;
                        case 1466296994:
                            if (action.equals("com.google.android.libraries.internal.growth.growthkit.LOG_DEBUG_DATA")) {
                                c2 = 3;
                                c = 4;
                                break;
                            }
                            c2 = 3;
                            break;
                        case 1742998601:
                            if (action.equals("com.google.android.libraries.internal.growth.growthkit.ADD_PREVIEW_PROMO")) {
                                c2 = 3;
                                c = 3;
                                break;
                            }
                            c2 = 3;
                            break;
                        case 1943132320:
                            if (action.equals("com.google.android.libraries.internal.growth.growthkit.ADD_PROMO")) {
                                c = 0;
                            }
                            c2 = 3;
                            break;
                    }
                    switch (c) {
                        case 0:
                            try {
                                final String stringExtra = intent.getStringExtra("account");
                                final ethk ethkVar = (ethk) evsn.parseFrom(ethk.a, Base64.decode(intent.getStringExtra("proto"), 0));
                                ((eksl) ((eksl) ekspVar.h()).h("com/google/android/libraries/internal/growth/growthkit/internal/debug/TestingToolsBroadcastReceiver", "storePromotion", 586, "TestingToolsBroadcastReceiver.java")).q("Saving custom promotion received from broadcast.");
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(c(ethkVar));
                                if (fbdp.b()) {
                                    for (String str : this.g.a()) {
                                        arrayList.add(((dski) this.b.a(str)).a());
                                        arrayList.add(((dski) this.d.a(str)).a());
                                    }
                                }
                                if (fbdp.c()) {
                                    arrayList.add(((dski) this.b.a(null)).a());
                                    arrayList.add(((dski) this.d.a(null)).a());
                                }
                                listenableFutureI = eooq.f(eork.c(arrayList).b(eiid.c(new eooy() { // from class: dsci
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.eooy
                                    public final ListenableFuture a() {
                                        dski dskiVar = (dski) this.a.b.a(stringExtra);
                                        ethk ethkVar2 = ethkVar;
                                        return dskiVar.d(dskj.a(ethkVar2), ethkVar2);
                                    }
                                }), this.h), new ejvr() { // from class: dscj
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.ejvr
                                    public final Object apply(Object obj) {
                                        eksp ekspVar2 = TestingToolsBroadcastReceiver.a;
                                        return true;
                                    }
                                }, eoqg.a);
                            } catch (Exception e) {
                                ((eksl) ((eksl) ((eksl) a.i()).g(e)).h("com/google/android/libraries/internal/growth/growthkit/internal/debug/TestingToolsBroadcastReceiver", "addPromo", (char) 502, "TestingToolsBroadcastReceiver.java")).q("Failed to parse custom promotion received in BroadcastReceiver");
                                listenableFutureI = eork.i(false);
                            }
                            dxlc.a(listenableFutureI, new ejwy() { // from class: dscn
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejwy
                                public final void a(Object obj) {
                                    eksp ekspVar2 = TestingToolsBroadcastReceiver.a;
                                    TestingToolsBroadcastReceiver.b(pendingResultGoAsync, true != ((Boolean) obj).booleanValue() ? -1 : 0);
                                }
                            }, new ejwy() { // from class: dsbt
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejwy
                                public final void a(Object obj) {
                                    ((eksl) ((eksl) ((eksl) TestingToolsBroadcastReceiver.a.i()).g((Throwable) obj)).h("com/google/android/libraries/internal/growth/growthkit/internal/debug/TestingToolsBroadcastReceiver", "onReceive", 215, "TestingToolsBroadcastReceiver.java")).t("Failed to perform action %s", action);
                                    TestingToolsBroadcastReceiver.b(pendingResultGoAsync, -1);
                                }
                            });
                            break;
                        case 1:
                            try {
                                String stringExtra2 = intent.getStringExtra("account");
                                ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("promo_ids");
                                ArrayList arrayList2 = new ArrayList(stringArrayListExtra.size());
                                Iterator<String> it = stringArrayListExtra.iterator();
                                while (it.hasNext()) {
                                    arrayList2.add(((dski) this.b.a(stringExtra2)).e(it.next()));
                                }
                                listenableFutureI = eooq.f(eork.e(arrayList2), new ejvr() { // from class: dsbx
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.ejvr
                                    public final Object apply(Object obj) {
                                        eksp ekspVar2 = TestingToolsBroadcastReceiver.a;
                                        return true;
                                    }
                                }, eoqg.a);
                            } catch (Exception e2) {
                                ((eksl) ((eksl) ((eksl) a.i()).g(e2)).h("com/google/android/libraries/internal/growth/growthkit/internal/debug/TestingToolsBroadcastReceiver", "deletePromos", (char) 519, "TestingToolsBroadcastReceiver.java")).q("Failed to parse custom promotion received in BroadcastReceiver");
                                listenableFutureI = eork.i(false);
                            }
                            dxlc.a(listenableFutureI, new ejwy() { // from class: dscn
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejwy
                                public final void a(Object obj) {
                                    eksp ekspVar2 = TestingToolsBroadcastReceiver.a;
                                    TestingToolsBroadcastReceiver.b(pendingResultGoAsync, true != ((Boolean) obj).booleanValue() ? -1 : 0);
                                }
                            }, new ejwy() { // from class: dsbt
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejwy
                                public final void a(Object obj) {
                                    ((eksl) ((eksl) ((eksl) TestingToolsBroadcastReceiver.a.i()).g((Throwable) obj)).h("com/google/android/libraries/internal/growth/growthkit/internal/debug/TestingToolsBroadcastReceiver", "onReceive", 215, "TestingToolsBroadcastReceiver.java")).t("Failed to perform action %s", action);
                                    TestingToolsBroadcastReceiver.b(pendingResultGoAsync, -1);
                                }
                            });
                            break;
                        case 2:
                            try {
                                listenableFutureI = eooq.f(((dski) this.b.a(intent.getStringExtra("account"))).a(), new ejvr() { // from class: dscm
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.ejvr
                                    public final Object apply(Object obj) {
                                        eksp ekspVar2 = TestingToolsBroadcastReceiver.a;
                                        return true;
                                    }
                                }, eoqg.a);
                            } catch (Exception e3) {
                                ((eksl) ((eksl) ((eksl) a.i()).g(e3)).h("com/google/android/libraries/internal/growth/growthkit/internal/debug/TestingToolsBroadcastReceiver", "deleteAllPromos", (char) 532, "TestingToolsBroadcastReceiver.java")).q("Failed to parse custom promotion received in BroadcastReceiver");
                                listenableFutureI = eork.i(false);
                            }
                            dxlc.a(listenableFutureI, new ejwy() { // from class: dscn
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejwy
                                public final void a(Object obj) {
                                    eksp ekspVar2 = TestingToolsBroadcastReceiver.a;
                                    TestingToolsBroadcastReceiver.b(pendingResultGoAsync, true != ((Boolean) obj).booleanValue() ? -1 : 0);
                                }
                            }, new ejwy() { // from class: dsbt
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejwy
                                public final void a(Object obj) {
                                    ((eksl) ((eksl) ((eksl) TestingToolsBroadcastReceiver.a.i()).g((Throwable) obj)).h("com/google/android/libraries/internal/growth/growthkit/internal/debug/TestingToolsBroadcastReceiver", "onReceive", 215, "TestingToolsBroadcastReceiver.java")).t("Failed to perform action %s", action);
                                    TestingToolsBroadcastReceiver.b(pendingResultGoAsync, -1);
                                }
                            });
                            break;
                        case 3:
                            try {
                                ethk ethkVar2 = (ethk) evsn.parseFrom(ethk.a, Base64.decode(intent.getStringExtra("proto"), 0));
                                String strA = dskj.a(ethkVar2);
                                ((eksl) ((eksl) ekspVar.h()).h("com/google/android/libraries/internal/growth/growthkit/internal/debug/TestingToolsBroadcastReceiver", "storePreviewPromotion", 620, "TestingToolsBroadcastReceiver.java")).q("Saving custom preview promotion received from broadcast.");
                                ArrayList arrayList3 = new ArrayList();
                                arrayList3.add(c(ethkVar2));
                                if (fbdp.b()) {
                                    for (String str2 : this.g.a()) {
                                        arrayList3.add(((dski) this.b.a(str2)).b(ekgp.l(strA, ethkVar2)));
                                        arrayList3.add(((dski) this.d.a(str2)).a());
                                    }
                                }
                                if (fbdp.c()) {
                                    arrayList3.add(((dski) this.b.a(null)).b(ekgp.l(strA, ethkVar2)));
                                    arrayList3.add(((dski) this.d.a(null)).a());
                                }
                                listenableFutureI = eork.c(arrayList3).a(new Callable() { // from class: dsce
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.concurrent.Callable
                                    public final Object call() {
                                        eksp ekspVar2 = TestingToolsBroadcastReceiver.a;
                                        return true;
                                    }
                                }, eoqg.a);
                            } catch (Exception e4) {
                                ((eksl) ((eksl) ((eksl) a.i()).g(e4)).h("com/google/android/libraries/internal/growth/growthkit/internal/debug/TestingToolsBroadcastReceiver", "addPreviewPromo", (char) 547, "TestingToolsBroadcastReceiver.java")).q("Failed to parse custom preview promotion received in BroadcastReceiver");
                                listenableFutureI = eork.i(false);
                            }
                            dxlc.a(listenableFutureI, new ejwy() { // from class: dscn
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejwy
                                public final void a(Object obj) {
                                    eksp ekspVar2 = TestingToolsBroadcastReceiver.a;
                                    TestingToolsBroadcastReceiver.b(pendingResultGoAsync, true != ((Boolean) obj).booleanValue() ? -1 : 0);
                                }
                            }, new ejwy() { // from class: dsbt
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejwy
                                public final void a(Object obj) {
                                    ((eksl) ((eksl) ((eksl) TestingToolsBroadcastReceiver.a.i()).g((Throwable) obj)).h("com/google/android/libraries/internal/growth/growthkit/internal/debug/TestingToolsBroadcastReceiver", "onReceive", 215, "TestingToolsBroadcastReceiver.java")).t("Failed to perform action %s", action);
                                    TestingToolsBroadcastReceiver.b(pendingResultGoAsync, -1);
                                }
                            });
                            break;
                        case 4:
                            try {
                                String stringExtra3 = intent.getStringExtra("account");
                                final ListenableFuture listenableFutureC = ((dski) this.b.a(stringExtra3)).c();
                                final ListenableFuture listenableFutureC2 = this.c.c();
                                final ListenableFuture listenableFutureD = this.e.d(stringExtra3);
                                final ListenableFuture listenableFutureD2 = this.f.d(stringExtra3);
                                ArrayList arrayList4 = new ArrayList();
                                Iterator<E> it2 = ((ekgp) this.o).values().iterator();
                                while (it2.hasNext()) {
                                    arrayList4.add(((dsso) it2.next()).b());
                                }
                                final ListenableFuture listenableFutureE = eork.e(arrayList4);
                                ListenableFuture[] listenableFutureArr = new ListenableFuture[5];
                                listenableFutureArr[0] = listenableFutureC;
                                listenableFutureArr[1] = listenableFutureC2;
                                listenableFutureArr[2] = listenableFutureD;
                                listenableFutureArr[c2] = listenableFutureD2;
                                listenableFutureArr[4] = listenableFutureE;
                                eorg eorgVarD = eork.d(listenableFutureArr);
                                Callable callable = new Callable() { // from class: dsby
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.concurrent.Callable
                                    public final Object call() {
                                        eksp ekspVar2 = TestingToolsBroadcastReceiver.a;
                                        Map map = (Map) listenableFutureD.get();
                                        Map map2 = (Map) listenableFutureD2.get();
                                        Map map3 = (Map) listenableFutureC.get();
                                        Map map4 = (Map) listenableFutureC2.get();
                                        List<dssq> list = (List) ((eooi) listenableFutureE).q();
                                        for (Map.Entry entry : map.entrySet()) {
                                            etkl etklVar = (etkl) entry.getKey();
                                            ((eksl) ((eksl) TestingToolsBroadcastReceiver.a.h()).h("com/google/android/libraries/internal/growth/growthkit/internal/debug/TestingToolsBroadcastReceiver", "printDebugData", 726, "TestingToolsBroadcastReceiver.java")).J("ClearcutEvent[package: %s, log_source: %s, event_code: %s] Count: %d", etklVar.e, Integer.valueOf(etklVar.c), Integer.valueOf(etklVar.d), entry.getValue());
                                        }
                                        for (Map.Entry entry2 : map2.entrySet()) {
                                            etot etotVar = (etot) entry2.getKey();
                                            eksl ekslVar = (eksl) ((eksl) TestingToolsBroadcastReceiver.a.h()).h("com/google/android/libraries/internal/growth/growthkit/internal/debug/TestingToolsBroadcastReceiver", "printDebugData", 736, "TestingToolsBroadcastReceiver.java");
                                            etor etorVarB = etor.b(etotVar.d);
                                            if (etorVarB == null) {
                                                etorVarB = etor.UNKNOWN;
                                            }
                                            ekslVar.I("VisualElementEvent[action: %s, path: %s] Count: %d", etorVarB.name(), TextUtils.join(", ", etotVar.c), entry2.getValue());
                                        }
                                        for (ethk ethkVar3 : map3.values()) {
                                            eksl ekslVar2 = (eksl) ((eksl) TestingToolsBroadcastReceiver.a.h()).h("com/google/android/libraries/internal/growth/growthkit/internal/debug/TestingToolsBroadcastReceiver", "printDebugData", 744, "TestingToolsBroadcastReceiver.java");
                                            etht ethtVar = ethkVar3.c;
                                            if (ethtVar == null) {
                                                ethtVar = etht.a;
                                            }
                                            Integer numValueOf = Integer.valueOf(ethtVar.b);
                                            etht ethtVar2 = ethkVar3.c;
                                            if (ethtVar2 == null) {
                                                ethtVar2 = etht.a;
                                            }
                                            Integer numValueOf2 = Integer.valueOf(ethtVar2.c.d(0));
                                            etnj etnjVar = ethkVar3.f;
                                            if (etnjVar == null) {
                                                etnjVar = etnj.a;
                                            }
                                            etni etniVarB = etni.b(etnjVar.e);
                                            if (etniVarB == null) {
                                                etniVarB = etni.UITYPE_NONE;
                                            }
                                            String strName = etniVarB.name();
                                            etnj etnjVar2 = ethkVar3.f;
                                            if (etnjVar2 == null) {
                                                etnjVar2 = etnj.a;
                                            }
                                            StringBuilder sb = new StringBuilder();
                                            int i = etnjVar2.c;
                                            int iA = etne.a(i);
                                            int i2 = iA - 1;
                                            if (iA == 0) {
                                                throw null;
                                            }
                                            if (i2 == 0) {
                                                sb.append((i == 2 ? (etly) etnjVar2.d : etly.a).e);
                                            } else if (i2 == 2) {
                                                sb.append((i == 4 ? (etkb) etnjVar2.d : etkb.a).b);
                                            } else if (i2 == 3) {
                                                sb.append((i == 5 ? (etoh) etnjVar2.d : etoh.a).g);
                                            } else if (i2 == 4) {
                                                etly etlyVar = (i == 6 ? (etna) etnjVar2.d : etna.a).d;
                                                if (etlyVar == null) {
                                                    etlyVar = etly.a;
                                                }
                                                sb.append(etlyVar.e);
                                            }
                                            if (sb.length() > 0) {
                                                sb.insert(0, ". Title: ");
                                            }
                                            ekslVar2.J("Promotion[impressionCappingId: %d, mendelId: %d] uiType: %s%s", numValueOf, numValueOf2, strName, sb);
                                        }
                                        for (ethb ethbVar : map4.values()) {
                                            evvp evvpVar = ethbVar.d;
                                            if (evvpVar == null) {
                                                evvpVar = evvp.a;
                                            }
                                            long millis = TimeUnit.SECONDS.toMillis(evvpVar.b);
                                            evvp evvpVar2 = ethbVar.d;
                                            if (evvpVar2 == null) {
                                                evvpVar2 = evvp.a;
                                            }
                                            ((eksl) ((eksl) TestingToolsBroadcastReceiver.a.h()).h("com/google/android/libraries/internal/growth/growthkit/internal/debug/TestingToolsBroadcastReceiver", "printDebugData", 757, "TestingToolsBroadcastReceiver.java")).w("CappedPromotion[impressionCappingId: %d] expiration: %s", ethbVar.c, SimpleDateFormat.getDateTimeInstance().format(new Date(millis + TimeUnit.NANOSECONDS.toMillis(evvpVar2.c))));
                                        }
                                        for (dssq dssqVar : list) {
                                            dsss dsssVar = dssqVar.b;
                                            if (dsssVar.b() - 1 != 1) {
                                                ((eksl) ((eksl) TestingToolsBroadcastReceiver.a.h()).h("com/google/android/libraries/internal/growth/growthkit/internal/debug/TestingToolsBroadcastReceiver", "printDebugData", 774, "TestingToolsBroadcastReceiver.java")).t("App State[id: %s, value: INVALID]", dssqVar.a);
                                            } else {
                                                ((eksl) ((eksl) TestingToolsBroadcastReceiver.a.h()).h("com/google/android/libraries/internal/growth/growthkit/internal/debug/TestingToolsBroadcastReceiver", "printDebugData", 766, "TestingToolsBroadcastReceiver.java")).B("App State[id: %s, value: %d]", dssqVar.a, dsssVar.a());
                                            }
                                        }
                                        return null;
                                    }
                                };
                                eoqg eoqgVar = eoqg.a;
                                listenableFutureI = eooq.f(eorgVarD.a(callable, eoqgVar), new ejvr() { // from class: dsbz
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.ejvr
                                    public final Object apply(Object obj) {
                                        eksp ekspVar2 = TestingToolsBroadcastReceiver.a;
                                        return true;
                                    }
                                }, eoqgVar);
                            } catch (Exception e5) {
                                ((eksl) ((eksl) ((eksl) a.i()).g(e5)).h("com/google/android/libraries/internal/growth/growthkit/internal/debug/TestingToolsBroadcastReceiver", "logDebugData", (char) 680, "TestingToolsBroadcastReceiver.java")).q("Failed to dump event counts in BroadcastReceiver");
                                listenableFutureI = eork.i(false);
                            }
                            dxlc.a(listenableFutureI, new ejwy() { // from class: dscn
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejwy
                                public final void a(Object obj) {
                                    eksp ekspVar2 = TestingToolsBroadcastReceiver.a;
                                    TestingToolsBroadcastReceiver.b(pendingResultGoAsync, true != ((Boolean) obj).booleanValue() ? -1 : 0);
                                }
                            }, new ejwy() { // from class: dsbt
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejwy
                                public final void a(Object obj) {
                                    ((eksl) ((eksl) ((eksl) TestingToolsBroadcastReceiver.a.i()).g((Throwable) obj)).h("com/google/android/libraries/internal/growth/growthkit/internal/debug/TestingToolsBroadcastReceiver", "onReceive", 215, "TestingToolsBroadcastReceiver.java")).t("Failed to perform action %s", action);
                                    TestingToolsBroadcastReceiver.b(pendingResultGoAsync, -1);
                                }
                            });
                            break;
                        case 5:
                            ((eksl) ((eksl) ekspVar.h()).h("com/google/android/libraries/internal/growth/growthkit/internal/debug/TestingToolsBroadcastReceiver", "sync", 424, "TestingToolsBroadcastReceiver.java")).q("Syncing all accounts with the server.");
                            listenableFutureI = eooq.f(eooq.f(eoqt.t(this.k.submit(new Callable() { // from class: dsbs
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.concurrent.Callable
                                public final Object call() {
                                    try {
                                        dedi.a(this.a.l);
                                        return true;
                                    } catch (dcen | dceo e6) {
                                        ((eksl) ((eksl) ((eksl) TestingToolsBroadcastReceiver.a.i()).g(e6)).h("com/google/android/libraries/internal/growth/growthkit/internal/debug/TestingToolsBroadcastReceiver", "sync", (char) 435, "TestingToolsBroadcastReceiver.java")).q("Failed to install security provider, GrowthKit sync can't run.");
                                        return false;
                                    }
                                }
                            })), eiid.a(new ejvr() { // from class: dscd
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejvr
                                public final Object apply(Object obj) {
                                    if (!((Boolean) obj).booleanValue()) {
                                        return false;
                                    }
                                    TestingToolsBroadcastReceiver testingToolsBroadcastReceiver = this.a;
                                    if (!((Boolean) testingToolsBroadcastReceiver.r.b()).booleanValue()) {
                                        return true;
                                    }
                                    try {
                                        Object obj2 = ((ejwt) testingToolsBroadcastReceiver.q).a;
                                        evjz evjzVar = evjz.COLLABORATOR_API_CALL;
                                        dxha dxhaVar = dxha.b;
                                        evjzVar.getClass();
                                        dxhaVar.getClass();
                                        dxft dxftVar = (dxft) fdxs.b(((dxno) obj2).b, fcyi.a, fdjz.a, new dxnn((dxno) obj2, evjzVar, dxhaVar, null)).get();
                                        if (dxftVar.i()) {
                                            return true;
                                        }
                                        ((eksl) ((eksl) ((eksl) TestingToolsBroadcastReceiver.a.j()).g(dxftVar.f())).h("com/google/android/libraries/internal/growth/growthkit/internal/debug/TestingToolsBroadcastReceiver", "sync", 461, "TestingToolsBroadcastReceiver.java")).q("Failed to register");
                                        return false;
                                    } catch (Exception e6) {
                                        ((eksl) ((eksl) ((eksl) TestingToolsBroadcastReceiver.a.j()).g(e6)).h("com/google/android/libraries/internal/growth/growthkit/internal/debug/TestingToolsBroadcastReceiver", "sync", (char) 465, "TestingToolsBroadcastReceiver.java")).q("Failed to register");
                                        return false;
                                    }
                                }
                            }), this.h), eiid.a(new ejvr() { // from class: dscg
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejvr
                                public final Object apply(Object obj) {
                                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                                    TestingToolsBroadcastReceiver testingToolsBroadcastReceiver = this.a;
                                    if (!zBooleanValue) {
                                        return false;
                                    }
                                    try {
                                        return true;
                                    } catch (Exception e6) {
                                        ((eksl) ((eksl) ((eksl) TestingToolsBroadcastReceiver.a.j()).g(e6)).h("com/google/android/libraries/internal/growth/growthkit/internal/debug/TestingToolsBroadcastReceiver", "sync", (char) 485, "TestingToolsBroadcastReceiver.java")).q("Failed to sync");
                                        return false;
                                    }
                                }
                            }), this.h);
                            dxlc.a(listenableFutureI, new ejwy() { // from class: dscn
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejwy
                                public final void a(Object obj) {
                                    eksp ekspVar2 = TestingToolsBroadcastReceiver.a;
                                    TestingToolsBroadcastReceiver.b(pendingResultGoAsync, true != ((Boolean) obj).booleanValue() ? -1 : 0);
                                }
                            }, new ejwy() { // from class: dsbt
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejwy
                                public final void a(Object obj) {
                                    ((eksl) ((eksl) ((eksl) TestingToolsBroadcastReceiver.a.i()).g((Throwable) obj)).h("com/google/android/libraries/internal/growth/growthkit/internal/debug/TestingToolsBroadcastReceiver", "onReceive", 215, "TestingToolsBroadcastReceiver.java")).t("Failed to perform action %s", action);
                                    TestingToolsBroadcastReceiver.b(pendingResultGoAsync, -1);
                                }
                            });
                            break;
                        case 6:
                            try {
                                ArrayList arrayList5 = new ArrayList();
                                arrayList5.add(this.e.c());
                                arrayList5.add(this.f.c());
                                arrayList5.add(this.c.a());
                                eorg eorgVarA = eork.a(arrayList5);
                                Callable callable2 = new Callable() { // from class: dsbu
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.concurrent.Callable
                                    public final Object call() {
                                        ((eksl) ((eksl) TestingToolsBroadcastReceiver.a.h()).h("com/google/android/libraries/internal/growth/growthkit/internal/debug/TestingToolsBroadcastReceiver", "clearCounters", 696, "TestingToolsBroadcastReceiver.java")).q("Cleared all counters");
                                        return null;
                                    }
                                };
                                eoqg eoqgVar2 = eoqg.a;
                                listenableFutureI = eooq.f(eorgVarA.a(callable2, eoqgVar2), new ejvr() { // from class: dsbv
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.ejvr
                                    public final Object apply(Object obj) {
                                        eksp ekspVar2 = TestingToolsBroadcastReceiver.a;
                                        return true;
                                    }
                                }, eoqgVar2);
                            } catch (Exception e6) {
                                ((eksl) ((eksl) ((eksl) a.i()).g(e6)).h("com/google/android/libraries/internal/growth/growthkit/internal/debug/TestingToolsBroadcastReceiver", "clearCounters", (char) 704, "TestingToolsBroadcastReceiver.java")).q("Failed to clear event counts in BroadcastReceiver");
                                listenableFutureI = eork.i(false);
                            }
                            dxlc.a(listenableFutureI, new ejwy() { // from class: dscn
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejwy
                                public final void a(Object obj) {
                                    eksp ekspVar2 = TestingToolsBroadcastReceiver.a;
                                    TestingToolsBroadcastReceiver.b(pendingResultGoAsync, true != ((Boolean) obj).booleanValue() ? -1 : 0);
                                }
                            }, new ejwy() { // from class: dsbt
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejwy
                                public final void a(Object obj) {
                                    ((eksl) ((eksl) ((eksl) TestingToolsBroadcastReceiver.a.i()).g((Throwable) obj)).h("com/google/android/libraries/internal/growth/growthkit/internal/debug/TestingToolsBroadcastReceiver", "onReceive", 215, "TestingToolsBroadcastReceiver.java")).t("Failed to perform action %s", action);
                                    TestingToolsBroadcastReceiver.b(pendingResultGoAsync, -1);
                                }
                            });
                            break;
                        case 7:
                            final ListenableFuture listenableFutureC3 = ((dski) this.b.a(intent.getExtras().getString("account"))).c();
                            final ListenableFuture listenableFutureC4 = this.c.c();
                            eorg eorgVarD2 = eork.d(listenableFutureC3, listenableFutureC4);
                            Callable callable3 = new Callable() { // from class: dscb
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.concurrent.Callable
                                public final Object call() {
                                    eksp ekspVar2 = TestingToolsBroadcastReceiver.a;
                                    Bundle bundle = new Bundle();
                                    dscx dscxVar = (dscx) dscy.a.createBuilder();
                                    Collection collectionValues = ((Map) listenableFutureC3.get()).values();
                                    dscxVar.copyOnWrite();
                                    dscy dscyVar = (dscy) dscxVar.instance;
                                    evtg evtgVar = dscyVar.b;
                                    if (!evtgVar.c()) {
                                        dscyVar.b = evsn.mutableCopy(evtgVar);
                                    }
                                    ListenableFuture listenableFuture = listenableFutureC4;
                                    evpz.addAll(collectionValues, dscyVar.b);
                                    bundle.putByteArray("promotion", ((dscy) dscxVar.build()).toByteArray());
                                    dscp dscpVar = (dscp) dscq.a.createBuilder();
                                    Collection collectionValues2 = ((Map) listenableFuture.get()).values();
                                    dscpVar.copyOnWrite();
                                    dscq dscqVar = (dscq) dscpVar.instance;
                                    evtg evtgVar2 = dscqVar.b;
                                    if (!evtgVar2.c()) {
                                        dscqVar.b = evsn.mutableCopy(evtgVar2);
                                    }
                                    BroadcastReceiver.PendingResult pendingResult = pendingResultGoAsync;
                                    evpz.addAll(collectionValues2, dscqVar.b);
                                    bundle.putByteArray("capped_promotion", ((dscq) dscpVar.build()).toByteArray());
                                    pendingResult.setResultExtras(bundle);
                                    return true;
                                }
                            };
                            eoqg eoqgVar3 = eoqg.a;
                            listenableFutureI = eooq.f(eorgVarD2.a(callable3, eoqgVar3), new ejvr() { // from class: dscc
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejvr
                                public final Object apply(Object obj) {
                                    eksp ekspVar2 = TestingToolsBroadcastReceiver.a;
                                    return true;
                                }
                            }, eoqgVar3);
                            dxlc.a(listenableFutureI, new ejwy() { // from class: dscn
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejwy
                                public final void a(Object obj) {
                                    eksp ekspVar2 = TestingToolsBroadcastReceiver.a;
                                    TestingToolsBroadcastReceiver.b(pendingResultGoAsync, true != ((Boolean) obj).booleanValue() ? -1 : 0);
                                }
                            }, new ejwy() { // from class: dsbt
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejwy
                                public final void a(Object obj) {
                                    ((eksl) ((eksl) ((eksl) TestingToolsBroadcastReceiver.a.i()).g((Throwable) obj)).h("com/google/android/libraries/internal/growth/growthkit/internal/debug/TestingToolsBroadcastReceiver", "onReceive", 215, "TestingToolsBroadcastReceiver.java")).t("Failed to perform action %s", action);
                                    TestingToolsBroadcastReceiver.b(pendingResultGoAsync, -1);
                                }
                            });
                            break;
                        case '\b':
                            Bundle extras = intent.getExtras();
                            String string = extras.getString("account");
                            final String string2 = extras.getString("promo_id");
                            listenableFutureI = eooq.f(((dski) this.p.a(string)).c(), new ejvr() { // from class: dsch
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejvr
                                public final Object apply(Object obj) {
                                    eksp ekspVar2 = TestingToolsBroadcastReceiver.a;
                                    Bundle bundle = new Bundle();
                                    dscv dscvVar = (dscv) dscw.a.createBuilder();
                                    for (dsde dsdeVar : ((Map) obj).values()) {
                                        ethk ethkVar3 = dsdeVar.c;
                                        if (ethkVar3 == null) {
                                            ethkVar3 = ethk.a;
                                        }
                                        etht ethtVar = ethkVar3.c;
                                        if (ethtVar == null) {
                                            ethtVar = etht.a;
                                        }
                                        if (string2.equals(dskj.b(ethtVar))) {
                                            dscvVar.copyOnWrite();
                                            dscw dscwVar = (dscw) dscvVar.instance;
                                            dsdeVar.getClass();
                                            evtg evtgVar = dscwVar.b;
                                            if (!evtgVar.c()) {
                                                dscwVar.b = evsn.mutableCopy(evtgVar);
                                            }
                                            dscwVar.b.add(dsdeVar);
                                        }
                                    }
                                    BroadcastReceiver.PendingResult pendingResult = pendingResultGoAsync;
                                    bundle.putByteArray("eval_result", ((dscw) dscvVar.build()).toByteArray());
                                    pendingResult.setResultExtras(bundle);
                                    return true;
                                }
                            }, eoqg.a);
                            dxlc.a(listenableFutureI, new ejwy() { // from class: dscn
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejwy
                                public final void a(Object obj) {
                                    eksp ekspVar2 = TestingToolsBroadcastReceiver.a;
                                    TestingToolsBroadcastReceiver.b(pendingResultGoAsync, true != ((Boolean) obj).booleanValue() ? -1 : 0);
                                }
                            }, new ejwy() { // from class: dsbt
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejwy
                                public final void a(Object obj) {
                                    ((eksl) ((eksl) ((eksl) TestingToolsBroadcastReceiver.a.i()).g((Throwable) obj)).h("com/google/android/libraries/internal/growth/growthkit/internal/debug/TestingToolsBroadcastReceiver", "onReceive", 215, "TestingToolsBroadcastReceiver.java")).t("Failed to perform action %s", action);
                                    TestingToolsBroadcastReceiver.b(pendingResultGoAsync, -1);
                                }
                            });
                            break;
                        case '\t':
                            Bundle extras2 = intent.getExtras();
                            final String string3 = extras2.getString("account");
                            final String string4 = extras2.getString("promo_id");
                            listenableFutureI = eooq.f(((dski) this.p.a(string3)).c(), new ejvr() { // from class: dsbw
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejvr
                                public final Object apply(Object obj) {
                                    for (Map.Entry entry : ((Map) obj).entrySet()) {
                                        ethk ethkVar3 = ((dsde) entry.getValue()).c;
                                        if (ethkVar3 == null) {
                                            ethkVar3 = ethk.a;
                                        }
                                        etht ethtVar = ethkVar3.c;
                                        if (ethtVar == null) {
                                            ethtVar = etht.a;
                                        }
                                        if (string4.equals(dskj.b(ethtVar))) {
                                            ((dski) this.a.p.a(string3)).e((String) entry.getKey());
                                        }
                                    }
                                    return true;
                                }
                            }, eoqg.a);
                            dxlc.a(listenableFutureI, new ejwy() { // from class: dscn
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejwy
                                public final void a(Object obj) {
                                    eksp ekspVar2 = TestingToolsBroadcastReceiver.a;
                                    TestingToolsBroadcastReceiver.b(pendingResultGoAsync, true != ((Boolean) obj).booleanValue() ? -1 : 0);
                                }
                            }, new ejwy() { // from class: dsbt
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejwy
                                public final void a(Object obj) {
                                    ((eksl) ((eksl) ((eksl) TestingToolsBroadcastReceiver.a.i()).g((Throwable) obj)).h("com/google/android/libraries/internal/growth/growthkit/internal/debug/TestingToolsBroadcastReceiver", "onReceive", 215, "TestingToolsBroadcastReceiver.java")).t("Failed to perform action %s", action);
                                    TestingToolsBroadcastReceiver.b(pendingResultGoAsync, -1);
                                }
                            });
                            break;
                        case '\n':
                            String string5 = intent.getExtras().getString("account");
                            final ListenableFuture listenableFutureD3 = this.e.d(string5);
                            final ListenableFuture listenableFutureD4 = this.f.d(string5);
                            eorg eorgVarD3 = eork.d(listenableFutureD3, listenableFutureD4);
                            Callable callable4 = new Callable() { // from class: dsck
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.concurrent.Callable
                                public final Object call() {
                                    eksp ekspVar2 = TestingToolsBroadcastReceiver.a;
                                    Bundle bundle = new Bundle();
                                    dscr dscrVar = (dscr) dscu.a.createBuilder();
                                    for (Map.Entry entry : ((Map) listenableFutureD3.get()).entrySet()) {
                                        dscs dscsVar = (dscs) dsct.a.createBuilder();
                                        etkl etklVar = (etkl) entry.getKey();
                                        dscsVar.copyOnWrite();
                                        dsct dsctVar = (dsct) dscsVar.instance;
                                        etklVar.getClass();
                                        dsctVar.c = etklVar;
                                        dsctVar.b = 1 | dsctVar.b;
                                        int iIntValue = ((Integer) entry.getValue()).intValue();
                                        dscsVar.copyOnWrite();
                                        dsct dsctVar2 = (dsct) dscsVar.instance;
                                        dsctVar2.b |= 2;
                                        dsctVar2.d = iIntValue;
                                        dsct dsctVar3 = (dsct) dscsVar.build();
                                        dscrVar.copyOnWrite();
                                        dscu dscuVar = (dscu) dscrVar.instance;
                                        dsctVar3.getClass();
                                        evtg evtgVar = dscuVar.b;
                                        if (!evtgVar.c()) {
                                            dscuVar.b = evsn.mutableCopy(evtgVar);
                                        }
                                        dscuVar.b.add(dsctVar3);
                                    }
                                    ListenableFuture listenableFuture = listenableFutureD4;
                                    bundle.putByteArray("clearcut", ((dscu) dscrVar.build()).toByteArray());
                                    dscz dsczVar = (dscz) dsdc.a.createBuilder();
                                    for (Map.Entry entry2 : ((Map) listenableFuture.get()).entrySet()) {
                                        dsda dsdaVar = (dsda) dsdb.a.createBuilder();
                                        etot etotVar = (etot) entry2.getKey();
                                        dsdaVar.copyOnWrite();
                                        dsdb dsdbVar = (dsdb) dsdaVar.instance;
                                        etotVar.getClass();
                                        dsdbVar.c = etotVar;
                                        dsdbVar.b |= 1;
                                        int iIntValue2 = ((Integer) entry2.getValue()).intValue();
                                        dsdaVar.copyOnWrite();
                                        dsdb dsdbVar2 = (dsdb) dsdaVar.instance;
                                        dsdbVar2.b |= 2;
                                        dsdbVar2.d = iIntValue2;
                                        dsdb dsdbVar3 = (dsdb) dsdaVar.build();
                                        dsczVar.copyOnWrite();
                                        dsdc dsdcVar = (dsdc) dsczVar.instance;
                                        dsdbVar3.getClass();
                                        evtg evtgVar2 = dsdcVar.b;
                                        if (!evtgVar2.c()) {
                                            dsdcVar.b = evsn.mutableCopy(evtgVar2);
                                        }
                                        dsdcVar.b.add(dsdbVar3);
                                    }
                                    BroadcastReceiver.PendingResult pendingResult = pendingResultGoAsync;
                                    bundle.putByteArray("visualelement", ((dsdc) dsczVar.build()).toByteArray());
                                    pendingResult.setResultExtras(bundle);
                                    return true;
                                }
                            };
                            eoqg eoqgVar4 = eoqg.a;
                            listenableFutureI = eooq.f(eorgVarD3.a(callable4, eoqgVar4), new ejvr() { // from class: dscl
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejvr
                                public final Object apply(Object obj) {
                                    eksp ekspVar2 = TestingToolsBroadcastReceiver.a;
                                    return true;
                                }
                            }, eoqgVar4);
                            dxlc.a(listenableFutureI, new ejwy() { // from class: dscn
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejwy
                                public final void a(Object obj) {
                                    eksp ekspVar2 = TestingToolsBroadcastReceiver.a;
                                    TestingToolsBroadcastReceiver.b(pendingResultGoAsync, true != ((Boolean) obj).booleanValue() ? -1 : 0);
                                }
                            }, new ejwy() { // from class: dsbt
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejwy
                                public final void a(Object obj) {
                                    ((eksl) ((eksl) ((eksl) TestingToolsBroadcastReceiver.a.i()).g((Throwable) obj)).h("com/google/android/libraries/internal/growth/growthkit/internal/debug/TestingToolsBroadcastReceiver", "onReceive", 215, "TestingToolsBroadcastReceiver.java")).t("Failed to perform action %s", action);
                                    TestingToolsBroadcastReceiver.b(pendingResultGoAsync, -1);
                                }
                            });
                            break;
                        case 11:
                            final String string6 = intent.getExtras().getString("account");
                            listenableFutureI = this.h.submit(new Callable() { // from class: dsca
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.concurrent.Callable
                                public final Object call() {
                                    String str3 = string6;
                                    dxvi dxvpVar = TextUtils.isEmpty(str3) ? dxwh.a : new dxvp(str3);
                                    BroadcastReceiver.PendingResult pendingResult = pendingResultGoAsync;
                                    TestingToolsBroadcastReceiver testingToolsBroadcastReceiver = this.a;
                                    dxnr dxnrVarA = testingToolsBroadcastReceiver.a(dxvpVar, dxha.a);
                                    dxnr dxnrVarA2 = testingToolsBroadcastReceiver.a(dxvpVar, dxha.c);
                                    Bundle bundle = new Bundle();
                                    bundle.putInt("fcm_registration_status", dxnrVarA.a);
                                    bundle.putString("fcm_registered_environment", dxnrVarA.b);
                                    bundle.putInt("fetch_registration_status", dxnrVarA2.a);
                                    bundle.putString("fetch_registered_environment", dxnrVarA2.b);
                                    pendingResult.setResultExtras(bundle);
                                    return true;
                                }
                            });
                            dxlc.a(listenableFutureI, new ejwy() { // from class: dscn
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejwy
                                public final void a(Object obj) {
                                    eksp ekspVar2 = TestingToolsBroadcastReceiver.a;
                                    TestingToolsBroadcastReceiver.b(pendingResultGoAsync, true != ((Boolean) obj).booleanValue() ? -1 : 0);
                                }
                            }, new ejwy() { // from class: dsbt
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejwy
                                public final void a(Object obj) {
                                    ((eksl) ((eksl) ((eksl) TestingToolsBroadcastReceiver.a.i()).g((Throwable) obj)).h("com/google/android/libraries/internal/growth/growthkit/internal/debug/TestingToolsBroadcastReceiver", "onReceive", 215, "TestingToolsBroadcastReceiver.java")).t("Failed to perform action %s", action);
                                    TestingToolsBroadcastReceiver.b(pendingResultGoAsync, -1);
                                }
                            });
                            break;
                        default:
                            ((eksl) ((eksl) ekspVar.i()).h("com/google/android/libraries/internal/growth/growthkit/internal/debug/TestingToolsBroadcastReceiver", "onReceive", 208, "TestingToolsBroadcastReceiver.java")).t("Action not supported [%s]", action);
                            dxlc.a(listenableFutureI, new ejwy() { // from class: dscn
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejwy
                                public final void a(Object obj) {
                                    eksp ekspVar2 = TestingToolsBroadcastReceiver.a;
                                    TestingToolsBroadcastReceiver.b(pendingResultGoAsync, true != ((Boolean) obj).booleanValue() ? -1 : 0);
                                }
                            }, new ejwy() { // from class: dsbt
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejwy
                                public final void a(Object obj) {
                                    ((eksl) ((eksl) ((eksl) TestingToolsBroadcastReceiver.a.i()).g((Throwable) obj)).h("com/google/android/libraries/internal/growth/growthkit/internal/debug/TestingToolsBroadcastReceiver", "onReceive", 215, "TestingToolsBroadcastReceiver.java")).t("Failed to perform action %s", action);
                                    TestingToolsBroadcastReceiver.b(pendingResultGoAsync, -1);
                                }
                            });
                            break;
                    }
                } else {
                    ((eksl) ((eksl) ekspVar.j()).h("com/google/android/libraries/internal/growth/growthkit/internal/debug/TestingToolsBroadcastReceiver", "onReceive", 164, "TestingToolsBroadcastReceiver.java")).q("Testing Feature is not enabled. Did you forget to override the phenotype flag?");
                    setResultCode(-2);
                }
                eifpVarA.close();
            } finally {
            }
        } catch (Exception e7) {
            ((eksl) ((eksl) ((eksl) a.j()).g(e7)).h("com/google/android/libraries/internal/growth/growthkit/internal/debug/TestingToolsBroadcastReceiver", "onReceive", (char) 158, "TestingToolsBroadcastReceiver.java")).q("Failed to initialize TestingToolsBroadcastReceiver");
        }
    }
}

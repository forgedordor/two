package defpackage;

import android.accounts.Account;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.text.TextUtils;
import androidx.car.app.navigation.model.Maneuver;
import com.android.vcard.VCardConfig;
import com.google.android.libraries.geller.portable.Geller;
import com.google.android.libraries.geller.portable.GellerException;
import com.google.android.libraries.geller.portable.database.GellerDatabase;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class drdi implements drcx {
    public static final ekrg a = ekrg.c("com/google/android/libraries/geller/gellersync/GellerSyncSchedulerImpl");
    public static final ekhx b = ekhx.r(ewut.GELLER_CONFIG, ewut.PRIVACY_SETTINGS);
    public final ejwi c;
    public final Geller d;
    public final eway e;
    public final ejvr f;
    public final drcp g;
    public final Context h;
    public final ExecutorService j;
    private final ejya p;
    private final ExecutorService q;
    public final Object k = new Object();
    public boolean i = false;
    final Map l = new HashMap();
    final Map m = new HashMap();
    final Map n = new HashMap();
    final Map o = new HashMap();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public drdi(ejwi ejwiVar, Geller geller, duzr duzrVar, String str, ejvr ejvrVar, Set set, ejvr ejvrVar2, evrj evrjVar, Boolean bool, drbc drbcVar, ExecutorService executorService, ExecutorService executorService2, ExecutorService executorService3, Map map, ejya ejyaVar, ejwi ejwiVar2, ejwi ejwiVar3, Context context) {
        this.c = ejwiVar;
        this.d = geller;
        this.e = geller.e;
        this.f = ejvrVar2;
        this.p = ejyaVar;
        this.j = executorService;
        this.q = executorService2;
        this.h = context;
        this.g = new drcp(ejwiVar, geller, str, ejvrVar, set, ejvrVar2, evrjVar, bool, drbcVar, executorService, executorService2, executorService3, map, ejyaVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ekhx b(ekhx ekhxVar, dqzt dqztVar) {
        ekhv ekhvVar = new ekhv();
        ekqg ekqgVarListIterator = ekhxVar.listIterator();
        while (ekqgVarListIterator.hasNext()) {
            ewut ewutVar = (ewut) ekqgVarListIterator.next();
            if (dqztVar.a(ewutVar)) {
                ekhvVar.c(ewutVar);
            } else {
                ((ekrd) ((ekrd) a.j()).h("com/google/android/libraries/geller/gellersync/GellerSyncSchedulerImpl", "filterEnabled", 811, "GellerSyncSchedulerImpl.java")).t("Corpus: %s is disabled", ewutVar.name());
            }
        }
        return ekhvVar.g();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final synchronized ListenableFuture d(final String str, final String str2, final String str3, ejwi ejwiVar) {
        if (this.i) {
            return eork.i(true);
        }
        ekgi ekgiVar = new ekgi();
        ekqg ekqgVarListIterator = b.listIterator();
        while (ekqgVarListIterator.hasNext()) {
            ewut ewutVar = (ewut) ekqgVarListIterator.next();
            Geller geller = this.d;
            String strB = drds.b(this.c);
            excw excwVar = excw.a;
            exca excaVarA = dqzu.a();
            ewbf ewbfVar = (ewbf) ewbk.a.createBuilder();
            ewbfVar.copyOnWrite();
            ewbk ewbkVar = (ewbk) ewbfVar.instance;
            ewbkVar.b |= 1;
            ewbkVar.e = 1;
            ekgiVar.i(ewutVar, eika.k(geller.d(strB, ewutVar, (ewbk) ewbfVar.build(), excwVar, excaVarA), new eooz() { // from class: drdc
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.eooz
                public final ListenableFuture a(Object obj) {
                    ekrg ekrgVar = drdi.a;
                    return eork.i(Boolean.valueOf(((ewbm) obj).b.size() > 0));
                }
            }, this.j));
        }
        final ekgp ekgpVarC = ekgiVar.c();
        ListenableFuture listenableFutureA = eika.c(ekgpVarC.values()).a(new Callable() { // from class: drdo
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                ekgi ekgiVar2 = new ekgi();
                for (Map.Entry entry : ((ekgp) ekgpVarC).entrySet()) {
                    ekgiVar2.i(entry.getKey(), eork.q((Future) entry.getValue()));
                }
                return ekgiVar2.b();
            }
        }, this.q);
        eooz eoozVar = new eooz() { // from class: drcz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                ekrg ekrgVar = drdi.a;
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    if (!((Boolean) entry.getValue()).booleanValue()) {
                        ((ekrd) ((ekrd) drdi.a.h()).h("com/google/android/libraries/geller/gellersync/GellerSyncSchedulerImpl", "checkRequiredCorporaExist", 449, "GellerSyncSchedulerImpl.java")).t("Required corpus %s missing", ((ewut) entry.getKey()).name());
                        return eork.i(false);
                    }
                }
                return eork.i(true);
            }
        };
        ExecutorService executorService = this.j;
        return eika.k(eika.k(listenableFutureA, eoozVar, executorService), new eooz() { // from class: drdb
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                final drdi drdiVar = this.a;
                if (zBooleanValue) {
                    drdiVar.i = true;
                    return eork.i(true);
                }
                String str4 = str3;
                return eika.k(drdiVar.c(str, str2, str4, "geller_internal", drdi.b, ewvn.DOWNLOAD_REQUIRED_CORPORA, 4, 2, false), new eooz() { // from class: drda
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.eooz
                    public final ListenableFuture a(Object obj2) {
                        ekqg ekqgVarListIterator2 = ((ekgp) obj2).entrySet().listIterator();
                        while (ekqgVarListIterator2.hasNext()) {
                            Map.Entry entry = (Map.Entry) ekqgVarListIterator2.next();
                            drdm drdmVar = (drdm) entry.getValue();
                            if (!drdmVar.b().isEmpty()) {
                                ((ekrd) ((ekrd) drdi.a.j()).h("com/google/android/libraries/geller/gellersync/GellerSyncSchedulerImpl", "checkAndSyncRequiredCorpora", 409, "GellerSyncSchedulerImpl.java")).D("Failed to download required corpus: %s with failures %s", ((ewut) entry.getKey()).name(), drdmVar.b());
                                return eork.i(false);
                            }
                        }
                        drdiVar.i = true;
                        return eork.i(true);
                    }
                }, drdiVar.j);
            }
        }, executorService);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0081 A[Catch: all -> 0x00a4, TryCatch #0 {, blocks: (B:9:0x0029, B:11:0x0031, B:13:0x0039, B:15:0x0041, B:16:0x0043, B:18:0x0045, B:20:0x004d, B:21:0x0053, B:23:0x0055, B:25:0x005b, B:27:0x0063, B:28:0x0069, B:30:0x006b, B:32:0x0071, B:34:0x0079, B:35:0x007f, B:37:0x0081, B:38:0x009e), top: B:50:0x0029, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final ListenableFuture e(final ewuj ewujVar) {
        ekfw ekfwVar;
        ListenableFuture listenableFuture;
        ArrayList arrayList = new ArrayList();
        Object obj = this.k;
        synchronized (obj) {
            ekfwVar = new ekfw();
            for (ewut ewutVar : new evsz(ewujVar.d, ewuj.a)) {
                synchronized (obj) {
                    Map map = this.l;
                    if (map.containsKey(ewutVar) || this.n.containsKey(ewutVar) || this.o.containsKey(ewutVar)) {
                        Map map2 = this.o;
                        if (map2.containsKey(ewutVar)) {
                            listenableFuture = (ListenableFuture) map2.get(ewutVar);
                        } else if (map.containsKey(ewutVar) && !this.n.containsKey(ewutVar)) {
                            listenableFuture = (ListenableFuture) map.get(ewutVar);
                        } else if (!map.containsKey(ewutVar)) {
                            Map map3 = this.n;
                            if (map3.containsKey(ewutVar)) {
                                listenableFuture = (ListenableFuture) map3.get(ewutVar);
                            } else {
                                ((ekrd) ((ekrd) a.j()).h("com/google/android/libraries/geller/gellersync/GellerSyncSchedulerImpl", "getExistingGellerSyncForBatchSync", 903, "GellerSyncSchedulerImpl.java")).r("There was a scheduling bug where 2 syncs ran concurrently for corpus: %s", ewutVar.dC);
                                listenableFuture = eorv.a;
                            }
                        }
                    } else {
                        listenableFuture = eorv.a;
                    }
                    ekfwVar.h(listenableFuture);
                }
            }
            eorg eorgVarB = eork.b(eork.e(ekfwVar.g()), eork.e(arrayList));
            eooy eooyVarC = eiid.c(new eooy() { // from class: drdf
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                /* JADX WARN: Removed duplicated region for block: B:49:0x019b A[Catch: all -> 0x0292, TryCatch #0 {, blocks: (B:4:0x0009, B:6:0x0034, B:7:0x0036, B:10:0x003f, B:14:0x004a, B:16:0x005e, B:18:0x006b, B:20:0x0098, B:57:0x026b, B:58:0x027a, B:60:0x0280, B:61:0x0290, B:21:0x00a4, B:22:0x00ac, B:24:0x00b2, B:25:0x00bc, B:27:0x00c2, B:28:0x00d4, B:30:0x00eb, B:32:0x00f9, B:34:0x00fd, B:39:0x010e, B:56:0x01f1, B:40:0x011c, B:42:0x0128, B:44:0x0132, B:45:0x0158, B:47:0x015e, B:48:0x0185, B:49:0x019b, B:51:0x01a9, B:53:0x01b4, B:54:0x01c8, B:55:0x01cf, B:37:0x0104, B:31:0x00ee, B:17:0x0069), top: B:66:0x0009 }] */
                /* JADX WARN: Removed duplicated region for block: B:51:0x01a9 A[Catch: all -> 0x0292, TryCatch #0 {, blocks: (B:4:0x0009, B:6:0x0034, B:7:0x0036, B:10:0x003f, B:14:0x004a, B:16:0x005e, B:18:0x006b, B:20:0x0098, B:57:0x026b, B:58:0x027a, B:60:0x0280, B:61:0x0290, B:21:0x00a4, B:22:0x00ac, B:24:0x00b2, B:25:0x00bc, B:27:0x00c2, B:28:0x00d4, B:30:0x00eb, B:32:0x00f9, B:34:0x00fd, B:39:0x010e, B:56:0x01f1, B:40:0x011c, B:42:0x0128, B:44:0x0132, B:45:0x0158, B:47:0x015e, B:48:0x0185, B:49:0x019b, B:51:0x01a9, B:53:0x01b4, B:54:0x01c8, B:55:0x01cf, B:37:0x0104, B:31:0x00ee, B:17:0x0069), top: B:66:0x0009 }] */
                /* JADX WARN: Removed duplicated region for block: B:55:0x01cf A[Catch: all -> 0x0292, TryCatch #0 {, blocks: (B:4:0x0009, B:6:0x0034, B:7:0x0036, B:10:0x003f, B:14:0x004a, B:16:0x005e, B:18:0x006b, B:20:0x0098, B:57:0x026b, B:58:0x027a, B:60:0x0280, B:61:0x0290, B:21:0x00a4, B:22:0x00ac, B:24:0x00b2, B:25:0x00bc, B:27:0x00c2, B:28:0x00d4, B:30:0x00eb, B:32:0x00f9, B:34:0x00fd, B:39:0x010e, B:56:0x01f1, B:40:0x011c, B:42:0x0128, B:44:0x0132, B:45:0x0158, B:47:0x015e, B:48:0x0185, B:49:0x019b, B:51:0x01a9, B:53:0x01b4, B:54:0x01c8, B:55:0x01cf, B:37:0x0104, B:31:0x00ee, B:17:0x0069), top: B:66:0x0009 }] */
                /* JADX WARN: Type inference failed for: r5v12, types: [dtpi, java.lang.Object] */
                @Override // defpackage.eooy
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final ListenableFuture a() {
                    ejwi ejwiVar;
                    ewuj ewujVar2;
                    evsy evsyVar;
                    drcp drcpVar;
                    ListenableFuture listenableFutureJ;
                    ListenableFuture listenableFutureF;
                    drdi drdiVar = this.a;
                    Object obj2 = drdiVar.k;
                    ewuj ewujVar3 = ewujVar;
                    synchronized (obj2) {
                        Set setKeySet = drdiVar.m.keySet();
                        evsx evsxVar = ewujVar3.d;
                        evsy evsyVar2 = ewuj.a;
                        setKeySet.removeAll(new evsz(evsxVar, evsyVar2));
                        drcp drcpVar2 = drdiVar.g;
                        final ekhx<ewut> ekhxVarO = ekhx.o(new evsz(ewujVar3.d, evsyVar2));
                        String str = ewujVar3.e;
                        final ewvn ewvnVarB = ewvn.b(ewujVar3.f);
                        if (ewvnVarB == null) {
                            ewvnVarB = ewvn.UNKNOWN_REQUEST_REASON;
                        }
                        final int iA = ewvp.a(ewujVar3.g);
                        if (iA == 0) {
                            iA = 1;
                        }
                        int iA2 = ewvr.a(ewujVar3.h);
                        final int i = iA2 == 0 ? 1 : iA2;
                        final boolean z = ewujVar3.i;
                        drcpVar2.q = ewujVar3.j;
                        drcpVar2.r = ewujVar3.k;
                        drcpVar2.s = ewujVar3.l;
                        final ejwi ejwiVarJ = (ewujVar3.c & 256) != 0 ? ejwi.j(Integer.valueOf(ewujVar3.m)) : ejud.a;
                        final dqzt dqztVarA = drds.a(drcpVar2.f, str);
                        drdi drdiVar2 = drdiVar;
                        ((ekrd) ((ekrd) drcp.a.h()).h("com/google/android/libraries/geller/gellersync/GellerSyncClient", "startBatchSync", 193, "GellerSyncClient.java")).t("Starting batch sync for corpora: %s", ekhxVarO);
                        if (ekhxVarO.isEmpty()) {
                            listenableFutureF = eork.i(ekoj.a);
                            ewujVar2 = ewujVar3;
                            evsyVar = evsyVar2;
                        } else {
                            ekqg ekqgVarListIterator = ((ekon) drcpVar2.e).listIterator();
                            while (ekqgVarListIterator.hasNext()) {
                                drdn drdnVar = (drdn) ekqgVarListIterator.next();
                                ekqg ekqgVarListIterator2 = ekhxVarO.listIterator();
                                while (ekqgVarListIterator2.hasNext()) {
                                    drdnVar.c();
                                }
                            }
                            drcpVar2.p = 0;
                            Object objApply = drcpVar2.d.apply(str);
                            ejwi ejwiVar2 = drcpVar2.b;
                            ExecutorService executorService = drcpVar2.g;
                            String strB = drds.b(ejwiVar2);
                            ejwi ejwiVarJ2 = TextUtils.isEmpty(strB) ? ejud.a : ejwi.j(new Account(strB, "com.google"));
                            if (ekhxVarO instanceof Collection) {
                                if (ekhxVarO.isEmpty()) {
                                    listenableFutureJ = eork.i(ejud.a);
                                    ewujVar2 = ewujVar3;
                                    evsyVar = evsyVar2;
                                    drcpVar = drcpVar2;
                                }
                                final dvad dvadVar = ((dvag) objApply).a;
                                ejwiVar = dvadVar.c;
                                if (ejwiVar.g() || !ejwiVar.c().G()) {
                                    ewujVar2 = ewujVar3;
                                    evsyVar = evsyVar2;
                                    drcpVar = drcpVar2;
                                    if (ekis.b(ekhxVarO) == 1) {
                                        listenableFutureJ = ekis.p(ekhxVarO, new ejwm() { // from class: duzz
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.ejwm
                                            public final boolean a(Object obj3) {
                                                return GellerDatabase.b.contains(((ewut) obj3).name());
                                            }
                                        }) ? eork.h(new IllegalArgumentException("MddSyncContext can only be generated for a single GDD corpus, but multiple corpora were detected: ".concat(ekis.n(ekhxVarO)))) : eork.i(ejud.a);
                                    } else {
                                        final ekgp ekgpVar = dvadVar.a;
                                        listenableFutureJ = eika.j(dvadVar.b(ejwiVarJ2, (ewut) ekis.c(ekhxVarO, new ejwm() { // from class: dvaa
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.ejwm
                                            public final boolean a(Object obj3) {
                                                return ekgpVar.containsKey((ewut) obj3);
                                            }
                                        }).e(ewut.UNKNOWN)), new ejvr() { // from class: dvab
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: E */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            @Override // defpackage.ejvr
                                            public final Object apply(Object obj3) {
                                                ekgb ekgbVar = (ekgb) obj3;
                                                if (ekgbVar.isEmpty()) {
                                                    return ejud.a;
                                                }
                                                dtpr dtprVar = (dtpr) dtpv.a.createBuilder();
                                                dtprVar.copyOnWrite();
                                                dtpv dtpvVar = (dtpv) dtprVar.instance;
                                                dtpvVar.c |= 1;
                                                dtpvVar.e = 1;
                                                int size = ekgbVar.size();
                                                for (int i2 = 0; i2 < size; i2++) {
                                                    dtpy dtpyVarA = dvadVar.a((dtpy) ekgbVar.get(i2));
                                                    dtprVar.copyOnWrite();
                                                    dtpv dtpvVar2 = (dtpv) dtprVar.instance;
                                                    dtpyVarA.getClass();
                                                    evtg evtgVar = dtpvVar2.d;
                                                    if (!evtgVar.c()) {
                                                        dtpvVar2.d = evsn.mutableCopy(evtgVar);
                                                    }
                                                    dtpvVar2.d.add(dtpyVarA);
                                                }
                                                return ejwi.j((dtpv) dtprVar.build());
                                            }
                                        }, dvadVar.b);
                                    }
                                } else {
                                    final dtpr dtprVar = (dtpr) dtpv.a.createBuilder();
                                    dtprVar.copyOnWrite();
                                    dtpv dtpvVar = (dtpv) dtprVar.instance;
                                    dtpvVar.c |= 1;
                                    dtpvVar.e = 2;
                                    final ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                                    ArrayList arrayList2 = new ArrayList();
                                    for (final ewut ewutVar2 : ekhxVarO) {
                                        evsy evsyVar3 = evsyVar2;
                                        arrayList2.add(eika.j(dvadVar.b(ejwiVarJ2, ewutVar2), new ejvr() { // from class: duzw
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.ejvr
                                            public final Object apply(Object obj3) {
                                                ekgb ekgbVar = (ekgb) obj3;
                                                if (ekgbVar.isEmpty()) {
                                                    return null;
                                                }
                                                dtps dtpsVar = (dtps) dtpt.a.createBuilder();
                                                Iterator<E> it = ekgbVar.iterator();
                                                while (it.hasNext()) {
                                                    dtpy dtpyVarA = dvadVar.a((dtpy) it.next());
                                                    dtpsVar.copyOnWrite();
                                                    dtpt dtptVar = (dtpt) dtpsVar.instance;
                                                    dtpyVarA.getClass();
                                                    evtg evtgVar = dtptVar.b;
                                                    if (!evtgVar.c()) {
                                                        dtptVar.b = evsn.mutableCopy(evtgVar);
                                                    }
                                                    dtptVar.b.add(dtpyVarA);
                                                }
                                                concurrentHashMap.put(ewutVar2.name(), (dtpt) dtpsVar.build());
                                                return null;
                                            }
                                        }, dvadVar.b));
                                        ewujVar3 = ewujVar3;
                                        evsyVar2 = evsyVar3;
                                        drcpVar2 = drcpVar2;
                                    }
                                    ewujVar2 = ewujVar3;
                                    evsyVar = evsyVar2;
                                    drcpVar = drcpVar2;
                                    listenableFutureJ = dvat.c(arrayList2).a(new Callable() { // from class: duzx
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.concurrent.Callable
                                        public final Object call() {
                                            Map map4 = concurrentHashMap;
                                            if (map4.isEmpty()) {
                                                return ejud.a;
                                            }
                                            dtpr dtprVar2 = dtprVar;
                                            dtprVar2.copyOnWrite();
                                            dtpv dtpvVar2 = (dtpv) dtprVar2.instance;
                                            dtpv dtpvVar3 = dtpv.a;
                                            evub evubVar = dtpvVar2.f;
                                            if (!evubVar.b) {
                                                dtpvVar2.f = evubVar.a();
                                            }
                                            dtpvVar2.f.putAll(map4);
                                            return ejwi.j((dtpv) dtprVar2.build());
                                        }
                                    }, dvadVar.b);
                                }
                            } else {
                                if (ekhxVarO.iterator().hasNext()) {
                                    final dvad dvadVar2 = ((dvag) objApply).a;
                                    ejwiVar = dvadVar2.c;
                                    if (ejwiVar.g()) {
                                        ewujVar2 = ewujVar3;
                                        evsyVar = evsyVar2;
                                        drcpVar = drcpVar2;
                                        if (ekis.b(ekhxVarO) == 1) {
                                        }
                                    }
                                }
                                listenableFutureJ = eork.i(ejud.a);
                                ewujVar2 = ewujVar3;
                                evsyVar = evsyVar2;
                                drcpVar = drcpVar2;
                            }
                            ListenableFuture listenableFutureF2 = eooq.f(eika.j(listenableFutureJ, new ejvr() { // from class: dvaf
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                /* JADX DEBUG: Multi-variable search result rejected for r4v2, resolved type: MessageType */
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // defpackage.ejvr
                                public final Object apply(Object obj3) {
                                    ejwi ejwiVar3 = (ejwi) obj3;
                                    ewvk ewvkVar = (ewvk) ewvl.a.createBuilder();
                                    ewvkVar.copyOnWrite();
                                    ewvl ewvlVar = (ewvl) ewvkVar.instance;
                                    ewvlVar.c = ewvnVarB.h;
                                    ewvlVar.b |= 16;
                                    if (ejwiVar3.g()) {
                                        ewvkVar.e(dtpv.b, (dtpv) ejwiVar3.c());
                                    }
                                    return (ewvl) ewvkVar.build();
                                }
                            }, eoqg.a), eiid.a(new ejvr() { // from class: drdr
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                /* JADX DEBUG: Multi-variable search result rejected for r6v2, resolved type: MessageType */
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // defpackage.ejvr
                                public final Object apply(Object obj3) {
                                    ewvl ewvlVar = (ewvl) obj3;
                                    ewvk ewvkVar = (ewvk) ewvl.a.createBuilder(ewvlVar);
                                    ewvkVar.copyOnWrite();
                                    ewvl ewvlVar2 = (ewvl) ewvkVar.instance;
                                    ewvlVar2.d = iA - 1;
                                    ewvlVar2.b |= 32;
                                    ejwi ejwiVar3 = ejwiVarJ;
                                    if (ejwiVar3.g()) {
                                        evsl evslVar = ewvd.b;
                                        evsl evslVarCheckIsLite = evsn.checkIsLite(evslVar);
                                        ewvlVar.d(evslVarCheckIsLite);
                                        Object objL = ewvlVar.r.l(evslVarCheckIsLite.d);
                                        ewvc ewvcVar = (ewvc) ((ewvd) (objL == null ? evslVarCheckIsLite.b : evslVarCheckIsLite.c(objL))).toBuilder();
                                        int iIntValue = ((Integer) ejwiVar3.c()).intValue();
                                        ewvcVar.copyOnWrite();
                                        ewvd ewvdVar = (ewvd) ewvcVar.instance;
                                        ewvdVar.c |= 2;
                                        ewvdVar.d = iIntValue;
                                        ewvkVar.e(evslVar, (ewvd) ewvcVar.build());
                                    }
                                    return (ewvl) ewvkVar.build();
                                }
                            }), executorService);
                            final drcp drcpVar3 = drcpVar;
                            eooz eoozVarD = eiid.d(new eooz() { // from class: drbj
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.eooz
                                public final ListenableFuture a(Object obj3) {
                                    final ewvl ewvlVar = (ewvl) obj3;
                                    ewvn ewvnVarB2 = ewvn.b(ewvlVar.c);
                                    if (ewvnVarB2 == null) {
                                        ewvnVarB2 = ewvn.UNKNOWN_REQUEST_REASON;
                                    }
                                    final int i2 = i;
                                    dqzt dqztVar = dqztVarA;
                                    final ekhx ekhxVar = ekhxVarO;
                                    final drcp drcpVar4 = drcpVar3;
                                    return eooq.f(eoqt.t(drcpVar4.a(ekhxVar, dqztVar, i2, ewvnVarB2)), eiid.a(new ejvr() { // from class: drcn
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.ejvr
                                        public final Object apply(Object obj4) {
                                            ekgp ekgpVar2 = (ekgp) obj4;
                                            HashMap map4 = new HashMap();
                                            int i3 = i2;
                                            Set<ewut> set = ekhxVar;
                                            if (i3 != 3) {
                                                for (ewut ewutVar3 : set) {
                                                    ewul ewulVar = (ewul) ewum.a.createBuilder();
                                                    ewulVar.copyOnWrite();
                                                    ewum ewumVar = (ewum) ewulVar.instance;
                                                    ewumVar.c = ewutVar3.dC;
                                                    ewumVar.b |= 1;
                                                    map4.put(ewutVar3, (ewum) ewulVar.build());
                                                }
                                            }
                                            ewvl ewvlVar2 = ewvlVar;
                                            drcp drcpVar5 = drcpVar4;
                                            ejud ejudVar = ejud.a;
                                            return drcpVar5.c(set, ewvlVar2, i3, map4, ekgpVar2, ejudVar, ejudVar);
                                        }
                                    }), drcpVar4.i);
                                }
                            });
                            ExecutorService executorService2 = drcpVar3.h;
                            final ListenableFuture listenableFutureG = eooq.g(listenableFutureF2, eoozVarD, executorService2);
                            listenableFutureF = eooq.f(eooh.f(eooq.f(eoqt.t(eijs.d(new eopn() { // from class: drbt
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.eopn
                                public final Object a(eopt eoptVar) throws PackageManager.NameNotFoundException {
                                    ejwi ejwiVarA;
                                    Signature signature;
                                    drcp drcpVar4 = drcpVar3;
                                    String str2 = drcpVar4.s;
                                    String str3 = drcpVar4.r;
                                    drdj drdjVar = drcpVar4.l.a;
                                    fcox fcoxVar = new fcox(drdjVar.c, 443);
                                    fcoxVar.p(new drff(drdjVar.b));
                                    fbrg fbrgVar = new fbrg();
                                    fbqx fbqxVar = fbrg.c;
                                    int i2 = fbrb.d;
                                    fbrgVar.h(new fbqw("x-response-encoding", fbqxVar), "gzip");
                                    if (!ejwk.c(str2)) {
                                        Context context = drdjVar.a;
                                        fbrgVar.h(new fbqw("X-Goog-Api-Key", fbqxVar), str2);
                                        ejwi ejwiVarB = ejwi.i(context).b(new ejvr() { // from class: drdp
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.ejvr
                                            public final Object apply(Object obj3) {
                                                return ((Context) obj3).getPackageName();
                                            }
                                        });
                                        if (context == null) {
                                            ejwiVarA = ejud.a;
                                        } else {
                                            try {
                                                if (Build.VERSION.SDK_INT >= 28) {
                                                    PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), VCardConfig.FLAG_CONVERT_PHONETIC_NAME_STRINGS);
                                                    if (packageInfo == null || packageInfo.signingInfo == null) {
                                                        ((ekrd) ((ekrd) drdq.a.i()).h("com/google/android/libraries/geller/gellersync/util/GrpcMetadataUtil", "getAndroidCertificate", 121, "GrpcMetadataUtil.java")).t("Invalid signature for app %s", context.getPackageName());
                                                        ejwiVarA = ejud.a;
                                                    } else {
                                                        Signature[] apkContentsSigners = packageInfo.signingInfo.hasMultipleSigners() ? packageInfo.signingInfo.getApkContentsSigners() : packageInfo.signingInfo.getSigningCertificateHistory();
                                                        if (apkContentsSigners.length == 0 || (signature = apkContentsSigners[0]) == null) {
                                                            ((ekrd) ((ekrd) drdq.a.i()).h("com/google/android/libraries/geller/gellersync/util/GrpcMetadataUtil", "getAndroidCertificate", 129, "GrpcMetadataUtil.java")).t("Invalid signature for app %s", context.getPackageName());
                                                            ejwiVarA = ejud.a;
                                                        } else {
                                                            ejwiVarA = drdq.a(signature);
                                                        }
                                                    }
                                                } else {
                                                    PackageInfo packageInfo2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 64);
                                                    if (packageInfo2 == null || packageInfo2.signatures == null || packageInfo2.signatures.length == 0 || packageInfo2.signatures[0] == null) {
                                                        ((ekrd) ((ekrd) drdq.a.i()).h("com/google/android/libraries/geller/gellersync/util/GrpcMetadataUtil", "getAndroidCertificate", 142, "GrpcMetadataUtil.java")).t("Invalid signature for app %s", context.getPackageName());
                                                        ejwiVarA = ejud.a;
                                                    } else {
                                                        ejwiVarA = drdq.a(packageInfo2.signatures[0]);
                                                    }
                                                }
                                            } catch (PackageManager.NameNotFoundException e) {
                                                ((ekrd) ((ekrd) ((ekrd) drdq.a.i()).g(e)).h("com/google/android/libraries/geller/gellersync/util/GrpcMetadataUtil", "getAndroidCertificate", (char) 148, "GrpcMetadataUtil.java")).q("Could not find certificate for package");
                                                ejwiVarA = ejud.a;
                                            }
                                        }
                                        if (ejwiVarB.g() && ejwiVarA.g()) {
                                            fbqx fbqxVar2 = fbrg.c;
                                            fbrgVar.h(new fbqw("X-Android-Package", fbqxVar2), (String) ejwiVarB.c());
                                            fbrgVar.h(new fbqw("X-Android-Cert", fbqxVar2), (String) ejwiVarA.c());
                                        }
                                    }
                                    if (!ejwk.c(str3)) {
                                        fbrgVar.h(new fbqw("Cookie", fbrg.c), String.format("%s=%s; path=/*; domain=*.googleapis.com", "NID", str3));
                                    }
                                    Boolean bool = drcpVar4.k;
                                    evrj evrjVar = drcpVar4.j;
                                    fcoxVar.d(fboo.b);
                                    fcoxVar.i(new fcrz(fbrgVar));
                                    drbb drbbVar = new drbb(fcoxVar.a(), evrjVar, bool);
                                    eoptVar.a(drbbVar, drcpVar4.h);
                                    return drbbVar;
                                }
                            }, executorService2).g(new eopl() { // from class: drbu
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.eopl
                                public final eopy a(eopt eoptVar, Object obj3) {
                                    final drbb drbbVar = (drbb) obj3;
                                    final dqzt dqztVar = dqztVarA;
                                    final int i2 = i;
                                    eijs eijsVarC = eijs.c(listenableFutureG);
                                    final drcp drcpVar4 = drcpVar3;
                                    final boolean z2 = z;
                                    eopl eoplVar = new eopl() { // from class: drbq
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.eopl
                                        public final eopy a(eopt eoptVar2, Object obj4) {
                                            final ewun ewunVar = (ewun) obj4;
                                            final HashMap map4 = new HashMap();
                                            HashMap map5 = new HashMap();
                                            final HashMap map6 = new HashMap();
                                            final drcp drcpVar5 = drcpVar4;
                                            eijs eijsVarC2 = eijs.c(drcpVar5.b(drbbVar, dqztVar, i2, ewunVar, map4, map5, map6));
                                            final boolean z3 = z2;
                                            return eijsVarC2.g(new eopl() { // from class: drcj
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.eopl
                                                public final eopy a(eopt eoptVar3, Object obj5) {
                                                    final drcp drcpVar6;
                                                    final Map map7 = (Map) obj5;
                                                    ArrayList arrayList3 = new ArrayList();
                                                    final HashMap map8 = new HashMap();
                                                    final Map map9 = map4;
                                                    Iterator it = map9.keySet().iterator();
                                                    while (true) {
                                                        drcpVar6 = drcpVar5;
                                                        if (!it.hasNext()) {
                                                            break;
                                                        }
                                                        ewut ewutVar3 = (ewut) it.next();
                                                        draj drajVar = (draj) drcpVar6.m.get(ewutVar3);
                                                        if (drajVar != null) {
                                                            ewun ewunVar2 = ewunVar;
                                                            ejwi ejwiVar3 = drcpVar6.b;
                                                            ListenableFuture listenableFutureA = drajVar.a(ejwiVar3, ewunVar2, ekgb.n((Collection) map9.get(ewutVar3)));
                                                            if (drds.c(drds.b(ejwiVar3), ewutVar3, drcpVar6.c)) {
                                                                map8.put(ewutVar3, listenableFutureA);
                                                            } else {
                                                                arrayList3.add(listenableFutureA);
                                                            }
                                                        }
                                                    }
                                                    boolean z4 = z3;
                                                    final Map map10 = map6;
                                                    eorg eorgVarA = eork.a(map8.values());
                                                    eooy eooyVarC2 = eiid.c(new eooy() { // from class: drbn
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // defpackage.eooy
                                                        public final ListenableFuture a() {
                                                            ArrayList arrayList4 = new ArrayList();
                                                            HashSet hashSet = new HashSet();
                                                            Map map11 = map8;
                                                            Iterator it2 = map11.keySet().iterator();
                                                            Map map12 = map9;
                                                            Map map13 = map10;
                                                            while (true) {
                                                                final Map map14 = map7;
                                                                drcp drcpVar7 = drcpVar6;
                                                                if (!it2.hasNext()) {
                                                                    return eork.a(arrayList4).b(eiid.c(new eooy() { // from class: drbz
                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                        @Override // defpackage.eooy
                                                                        public final ListenableFuture a() {
                                                                            return eork.i(map14);
                                                                        }
                                                                    }), drcpVar7.h);
                                                                }
                                                                ewut ewutVar4 = (ewut) it2.next();
                                                                try {
                                                                    eork.q((Future) map11.get(ewutVar4));
                                                                    hashSet.add(ewutVar4);
                                                                    if (map13.containsKey(ewutVar4)) {
                                                                        final Geller geller = drcpVar7.c;
                                                                        final String strB2 = drds.b(drcpVar7.b);
                                                                        final ewvt ewvtVar = (ewvt) map13.get(ewutVar4);
                                                                        ejwl.m(true, "updateMetadata() not allowed if Geller is read-only");
                                                                        arrayList4.add(eika.h(new Callable() { // from class: drdy
                                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                            @Override // java.util.concurrent.Callable
                                                                            public final Object call() {
                                                                                ewvt ewvtVar2 = ewvtVar;
                                                                                Geller geller2 = geller;
                                                                                return Boolean.valueOf(geller2.nativeUpdateMetadata(geller2.a(), geller2.c.a(strB2), ewvtVar2.toByteArray(), true));
                                                                            }
                                                                        }, geller.b));
                                                                    }
                                                                    int i3 = ekgb.d;
                                                                    ekfw ekfwVar2 = new ekfw();
                                                                    for (ewuw ewuwVar : map12.containsKey(ewutVar4) ? (List) map12.get(ewutVar4) : ekoe.a) {
                                                                        if ((ewuwVar.b & 4) != 0) {
                                                                            ekfwVar2.h(ewuwVar.d);
                                                                        }
                                                                    }
                                                                    draf drafVar = new draf();
                                                                    drafVar.e(ekfwVar2.g());
                                                                    map14.put(ewutVar4, drafVar.a());
                                                                } catch (ExecutionException e) {
                                                                    draf drafVar2 = new draf();
                                                                    drafVar2.g(new drcq("Failed to commit downloads to the custom storage: ".concat(String.valueOf(e.getMessage())), e));
                                                                    map14.put(ewutVar4, drafVar2.a());
                                                                    ewutVar4.name();
                                                                }
                                                            }
                                                        }
                                                    });
                                                    ExecutorService executorService3 = drcpVar6.h;
                                                    final ListenableFuture listenableFutureB = eorgVarA.b(eooyVarC2, executorService3);
                                                    return z4 ? new eopy(eork.c(arrayList3).b(eiid.c(new eooy() { // from class: drck
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // defpackage.eooy
                                                        public final ListenableFuture a() {
                                                            return listenableFutureB;
                                                        }
                                                    }), executorService3)) : new eopy(listenableFutureB);
                                                }
                                            }, drcpVar5.h).a;
                                        }
                                    };
                                    ExecutorService executorService3 = drcpVar4.h;
                                    eijs eijsVarG = eijsVarC.g(eoplVar, executorService3);
                                    final ekhx ekhxVar = ekhxVarO;
                                    return eijsVarG.b(Exception.class, new eopo() { // from class: drbr
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.eopo
                                        public final Object a(eopt eoptVar2, Object obj4) {
                                            Exception exc = (Exception) obj4;
                                            return drcp.d(ekhxVar, exc, "Failed to generate BatchSyncRequest: ".concat(String.valueOf(exc.getMessage())));
                                        }
                                    }, executorService3).a;
                                }
                            }, executorService2).b(Exception.class, new eopo() { // from class: drbv
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.eopo
                                public final Object a(eopt eoptVar, Object obj3) {
                                    Exception exc = (Exception) obj3;
                                    return drcp.d(ekhxVarO, exc, "Failed to load GellerOneplatformClient: ".concat(String.valueOf(exc.getMessage())));
                                }
                            }, executorService2).h()), eiid.a(new ejvr() { // from class: drbk
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                /* JADX DEBUG: Multi-variable search result rejected for r13v5, resolved type: E */
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // defpackage.ejvr
                                public final Object apply(Object obj3) {
                                    drcp drcpVar4 = drcpVar3;
                                    Map map4 = (Map) obj3;
                                    ekon ekonVar = (ekon) drcpVar4.e;
                                    ekqg ekqgVarListIterator3 = ekonVar.listIterator();
                                    while (ekqgVarListIterator3.hasNext()) {
                                        drdn drdnVar2 = (drdn) ekqgVarListIterator3.next();
                                        ekgp.j(map4);
                                        drdnVar2.a();
                                    }
                                    for (ewut ewutVar3 : map4.keySet()) {
                                        final drdm drdmVar = (drdm) map4.get(ewutVar3);
                                        ekrg ekrgVar = drcp.a;
                                        ekrd ekrdVar = (ekrd) ((ekrd) ekrgVar.e()).h("com/google/android/libraries/geller/gellersync/GellerSyncClient", "startBatchSync", 242, "GellerSyncClient.java");
                                        String strName = ewutVar3.name();
                                        ejwi ejwiVar3 = drcpVar4.b;
                                        ekrdVar.K("Completed the sync for corpus: %s, account: %s. Changed %s elements. Uploaded %s elements. Recorded %s failures.", strName, drds.b(ejwiVar3), Integer.valueOf(drdmVar.d().size()), Integer.valueOf(drdmVar.e().size()), Integer.valueOf(((ekoe) drdmVar.b()).c));
                                        ((ekrd) ((ekrd) ekrgVar.e()).h("com/google/android/libraries/geller/gellersync/GellerSyncClient", "startBatchSync", 250, "GellerSyncClient.java")).t("Changed elements: %s", new ekri() { // from class: drcc
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.ekri
                                            public final Object a() {
                                                return ekjz.g(drdmVar.d().g(), new ejvr() { // from class: drbs
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // defpackage.ejvr
                                                    public final Object apply(Object obj4) {
                                                        return "\"" + ((String) obj4) + "\"";
                                                    }
                                                });
                                            }
                                        });
                                        ((ekrd) ((ekrd) ekrgVar.e()).h("com/google/android/libraries/geller/gellersync/GellerSyncClient", "startBatchSync", 257, "GellerSyncClient.java")).t("Uploaded elements: %s", new ekri() { // from class: drcd
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.ekri
                                            public final Object a() {
                                                return ekjz.g(drdmVar.e().g(), new ejvr() { // from class: drbf
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // defpackage.ejvr
                                                    public final Object apply(Object obj4) {
                                                        return "\"" + ((String) obj4) + "\"";
                                                    }
                                                });
                                            }
                                        });
                                        if (((ekrd) ekrgVar.e()).Q()) {
                                            for (int i2 = 0; i2 < ((ekoe) drdmVar.b()).c; i2++) {
                                                ((ekrd) ((ekrd) ((ekrd) ekrgVar.e()).g((Throwable) drdmVar.b().get(i2))).h("com/google/android/libraries/geller/gellersync/GellerSyncClient", "startBatchSync", 268, "GellerSyncClient.java")).r("Sync failure #%s", i2);
                                            }
                                        }
                                        ekqg ekqgVarListIterator4 = ekonVar.listIterator();
                                        while (ekqgVarListIterator4.hasNext()) {
                                            drdn drdnVar3 = (drdn) ekqgVarListIterator4.next();
                                            drdnVar3.b();
                                        }
                                    }
                                    return map4;
                                }
                            }), executorService), Exception.class, eiid.a(new ejvr() { // from class: drbl
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejvr
                                public final Object apply(Object obj3) {
                                    drcp drcpVar4;
                                    Exception exc = (Exception) obj3;
                                    ekgi ekgiVar = new ekgi();
                                    ekqg ekqgVarListIterator3 = ekhxVarO.listIterator();
                                    while (true) {
                                        drcpVar4 = drcpVar3;
                                        if (!ekqgVarListIterator3.hasNext()) {
                                            break;
                                        }
                                        ewut ewutVar3 = (ewut) ekqgVarListIterator3.next();
                                        draf drafVar = new draf();
                                        drafVar.g(new drcq("Geller oneplatform server generated an exception", exc));
                                        drdm drdmVarA = drafVar.a();
                                        ekrg ekrgVar = drcp.a;
                                        ekrd ekrdVar = (ekrd) ((ekrd) ekrgVar.e()).h("com/google/android/libraries/geller/gellersync/GellerSyncClient", "startBatchSync", 297, "GellerSyncClient.java");
                                        String strName = ewutVar3.name();
                                        ejwi ejwiVar3 = drcpVar4.b;
                                        ekrdVar.D("Failed the sync for corpus: %s, account: %s", strName, drds.b(ejwiVar3));
                                        ((ekrd) ((ekrd) ((ekrd) ekrgVar.e()).g(exc)).h("com/google/android/libraries/geller/gellersync/GellerSyncClient", "startBatchSync", (char) 302, "GellerSyncClient.java")).q("Sync failure cause");
                                        ewutVar3.name();
                                        ekgiVar.i(ewutVar3, drdmVarA);
                                        ekqg ekqgVarListIterator4 = ((ekon) drcpVar4.e).listIterator();
                                        while (ekqgVarListIterator4.hasNext()) {
                                            drdn drdnVar2 = (drdn) ekqgVarListIterator4.next();
                                            drdnVar2.b();
                                        }
                                    }
                                    ekqg ekqgVarListIterator5 = ((ekon) drcpVar4.e).listIterator();
                                    while (ekqgVarListIterator5.hasNext()) {
                                        drdn drdnVar3 = (drdn) ekqgVarListIterator5.next();
                                        ekgiVar.c();
                                        drdnVar3.a();
                                    }
                                    return ekgiVar.c();
                                }
                            }), executorService), eiid.a(new ejvr() { // from class: drbm
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejvr
                                public final Object apply(Object obj3) {
                                    return (Map) obj3;
                                }
                            }), executorService);
                        }
                        Iterator<T> it = new evsz(ewujVar2.d, evsyVar).iterator();
                        while (it.hasNext()) {
                            drdi drdiVar3 = drdiVar2;
                            drdiVar3.l.put((ewut) it.next(), listenableFutureF);
                            drdiVar2 = drdiVar3;
                        }
                    }
                    return listenableFutureF;
                }
            });
            ExecutorService executorService = this.j;
            final ListenableFuture listenableFutureB = eorgVarB.b(eooyVarC, executorService);
            return eork.b(listenableFutureB).a(eiid.l(new Callable() { // from class: drdg
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    ewuj ewujVar2 = ewujVar;
                    drdi drdiVar = this.a;
                    synchronized (drdiVar.k) {
                        drdiVar.l.keySet().removeAll(new evsz(ewujVar2.d, ewuj.a));
                    }
                    return (Map) eork.q(listenableFutureB);
                }
            }), executorService);
        }
        ekfwVar.h(listenableFuture);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.drcx
    public final ListenableFuture a(final String str, final String str2, final String str3, final ekhx ekhxVar, final ewvn ewvnVar, final int i, ejwi ejwiVar) {
        eway ewayVar = this.e;
        return (ewayVar.j.size() == 0 || !ekhxVar.equals(ekhx.r(ewut.GELLER_CONFIG, ewut.PRIVACY_SETTINGS))) ? ewayVar.e ? eika.k(d(str, str2, str3, ejwiVar), new eooz() { // from class: drcy
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                if (!((Boolean) obj).booleanValue()) {
                    return eork.h(new GellerException(10, "Unable to download Geller required corpora.", (byte[]) null));
                }
                int i2 = i;
                ewvn ewvnVar2 = ewvnVar;
                ekhx ekhxVar2 = ekhxVar;
                String str4 = str3;
                String str5 = str2;
                String str6 = str;
                drdi drdiVar = this.a;
                return drdiVar.c(str6, str5, str4, null, drdi.b(ekhxVar2, drds.a(drdiVar.f, null)), ewvnVar2, i2, 4, true);
            }
        }, this.j) : c(str, str2, str3, null, b(ekhxVar, drds.a(this.f, null)), ewvnVar, i, 4, true) : eika.k(c(str, str2, str3, null, ekhxVar, ewvnVar, i, 4, true), new eooz() { // from class: drdh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX DEBUG: Multi-variable search result rejected for r0v10, resolved type: E */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:162:0x02ea  */
            /* JADX WARN: Removed duplicated region for block: B:165:0x02f6  */
            /* JADX WARN: Removed duplicated region for block: B:172:0x0336 A[Catch: evtj -> 0x033f, evtj | ExecutionException -> 0x0341, TRY_ENTER, TryCatch #5 {evtj | ExecutionException -> 0x0341, blocks: (B:23:0x00b4, B:25:0x00d3, B:27:0x00e0, B:28:0x00e2, B:172:0x0336, B:173:0x033e), top: B:185:0x00b4 }] */
            /* JADX WARN: Removed duplicated region for block: B:196:0x0303 A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:21:0x009b A[LOOP:0: B:19:0x0095->B:21:0x009b, LOOP_END] */
            /* JADX WARN: Removed duplicated region for block: B:25:0x00d3 A[Catch: evtj -> 0x033f, evtj | ExecutionException -> 0x0341, TryCatch #5 {evtj | ExecutionException -> 0x0341, blocks: (B:23:0x00b4, B:25:0x00d3, B:27:0x00e0, B:28:0x00e2, B:172:0x0336, B:173:0x033e), top: B:185:0x00b4 }] */
            /* JADX WARN: Removed duplicated region for block: B:91:0x01f1  */
            @Override // defpackage.eooz
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final ListenableFuture a(Object obj) throws GellerException {
                evzq evzqVar;
                ewbm ewbmVar;
                Context context;
                String str4;
                int iA;
                Intent intentRegisterReceiver;
                ConnectivityManager connectivityManager;
                NetworkInfo activeNetworkInfo;
                final ekgp ekgpVar = (ekgp) obj;
                drdi drdiVar = this.a;
                String strB = drds.b(drdiVar.c);
                Geller geller = drdiVar.d;
                try {
                    byte[] bArrNativeReadMetadataForAllCorpora = geller.nativeReadMetadataForAllCorpora(geller.a(), geller.c.a(strB), "last_synced_timestamp");
                    try {
                        evrr evrrVarA = evrr.a();
                        evzqVar = evzq.a;
                        evzq evzqVar2 = (evzq) evsn.parseFrom(evzqVar, bArrNativeReadMetadataForAllCorpora, evrrVarA);
                        if (evzqVar2 == null || evzqVar2.b.size() == 0) {
                            ((ekrd) ((ekrd) Geller.a.d()).h("com/google/android/libraries/geller/portable/Geller", "readMetadataForAllCorpora", 725, "Geller.java")).t("read %s is empty", "last_synced_timestamp");
                        } else {
                            evzqVar = evzqVar2;
                        }
                    } catch (evtj e) {
                        ((ekrd) ((ekrd) ((ekrd) Geller.a.j()).g(e)).h("com/google/android/libraries/geller/portable/Geller", "readMetadataForAllCorpora", 730, "Geller.java")).q("readMetadataForAllCorpora failed while parsing proto.");
                        evzqVar = evzq.a;
                        ekgi ekgiVar = new ekgi();
                        while (r2.hasNext()) {
                        }
                        ekgp ekgpVarC = ekgiVar.c();
                        ekhv ekhvVar = new ekhv();
                        ewbmVar = (ewbm) eork.q(drdiVar.d.d(strB, ewut.GELLER_CONFIG, ewbk.a, excw.a, dqzu.a()));
                        if (ewbmVar.b.size() == 0) {
                        }
                    }
                } catch (GellerException e2) {
                    ((ekrd) ((ekrd) ((ekrd) Geller.a.j()).g(e2)).h("com/google/android/libraries/geller/portable/Geller", "readMetadataForAllCorpora", (char) 734, "Geller.java")).q("readMetadataForAllCorpora called failed.");
                    evzqVar = evzq.a;
                    ekgi ekgiVar2 = new ekgi();
                    while (r2.hasNext()) {
                    }
                    ekgp ekgpVarC2 = ekgiVar2.c();
                    ekhv ekhvVar2 = new ekhv();
                    ewbmVar = (ewbm) eork.q(drdiVar.d.d(strB, ewut.GELLER_CONFIG, ewbk.a, excw.a, dqzu.a()));
                    if (ewbmVar.b.size() == 0) {
                    }
                }
                ekgi ekgiVar22 = new ekgi();
                for (evzs evzsVar : evzqVar.b) {
                    ekgiVar22.i(evzsVar.c, evzsVar.e);
                }
                ekgp ekgpVarC22 = ekgiVar22.c();
                ekhv ekhvVar22 = new ekhv();
                try {
                    ewbmVar = (ewbm) eork.q(drdiVar.d.d(strB, ewut.GELLER_CONFIG, ewbk.a, excw.a, dqzu.a()));
                    if (ewbmVar.b.size() == 0) {
                        throw new GellerException(10, "Received empty response from geller.readElement for required corpora.", (byte[]) null);
                    }
                    boolean z = false;
                    evqe evqeVar = ((ewuw) ewbmVar.b.get(0)).e;
                    if (evqeVar == null) {
                        evqeVar = evqe.a;
                    }
                    exby exbyVar = (exby) evsn.parseFrom(exby.a, evqeVar.c, evrr.a());
                    Context context2 = drdiVar.h;
                    boolean z2 = (context2 == null || (connectivityManager = (ConnectivityManager) context2.getSystemService("connectivity")) == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || activeNetworkInfo.getType() != 1) ? false : true;
                    IntentFilter intentFilter = new IntentFilter("android.intent.action.BATTERY_CHANGED");
                    if (context2 != null && (intentRegisterReceiver = context2.registerReceiver(null, intentFilter)) != null && (intentRegisterReceiver.getIntExtra("status", -1) == 2 || intentRegisterReceiver.getIntExtra("plugged", -1) > 0)) {
                        z = true;
                    }
                    String str5 = (String) ekgpVarC22.getOrDefault("GELLER_CONFIG", "");
                    exce exceVar = exbyVar.e;
                    if (exceVar == null) {
                        exceVar = exce.a;
                    }
                    for (excd excdVar : exceVar.b) {
                        ewut ewutVarB = ewut.b(excdVar.b);
                        if (ewutVarB == null) {
                            ewutVarB = ewut.UNKNOWN;
                        }
                        ewut ewutVar = ewutVarB;
                        String strName = ewutVar.name();
                        for (ewvj ewvjVar : excdVar.c) {
                            String str6 = (String) ekgpVarC22.getOrDefault(strName, "");
                            ekgp ekgpVar2 = ekgpVarC22;
                            boolean z3 = z;
                            if (new evsz(drdiVar.e.j, eway.a).contains(ewutVar)) {
                                int i2 = ewvjVar.b;
                                if (((i2 & 2) == 0 || !ewvjVar.d || z3) && ((i2 & 4) == 0 || (iA = ewvf.a(ewvjVar.e)) == 0 || iA != 3 || z2)) {
                                    if ((i2 & 1) != 0) {
                                        int i3 = ewvjVar.c;
                                        if (!str5.isEmpty() && !str6.isEmpty()) {
                                            try {
                                                if (Long.parseLong(str6) + TimeUnit.HOURS.toMicros(i3) < Long.parseLong(str5)) {
                                                }
                                            } catch (NumberFormatException e3) {
                                                ((ekrd) ((ekrd) ((ekrd) drdi.a.j()).g(e3)).h("com/google/android/libraries/geller/gellersync/GellerSyncSchedulerImpl", "isTimeForSync", (char) 1045, "GellerSyncSchedulerImpl.java")).q("failure while calculating if corpus is ready to sync based on lastSyncedTimestamp");
                                            }
                                        } else if ((ewvjVar.b & 16) != 0 && ewvjVar.g.equals(null)) {
                                            if ((ewvjVar.b & 8) == 0 || (context = drdiVar.h) == null) {
                                                ewut ewutVarB2 = ewut.b(excdVar.b);
                                                if (ewutVarB2 == null) {
                                                    ewutVarB2 = ewut.UNKNOWN;
                                                }
                                                ekhvVar22.c(ewutVarB2);
                                            } else {
                                                int iA2 = ewvh.a(ewvjVar.f);
                                                if (iA2 == 0) {
                                                    str4 = "UNKNOWN_CLIENT_PROJECT_ID";
                                                    if (!str4.equals(context.getPackageName())) {
                                                    }
                                                } else {
                                                    switch (iA2) {
                                                        case 1:
                                                            break;
                                                        case 2:
                                                            str4 = "AGSA";
                                                            break;
                                                        case 3:
                                                            str4 = "GOOGLE_HOME_VALENS";
                                                            break;
                                                        case 4:
                                                            str4 = "ASSISTANT_IOS";
                                                            break;
                                                        case 5:
                                                            str4 = "ANDROID_SYSTEM_UI";
                                                            break;
                                                        case 6:
                                                            str4 = "GOOGLE_HOME_VENTO";
                                                            break;
                                                        case 7:
                                                            str4 = "GOOGLE_HOME_NEWMAN";
                                                            break;
                                                        case 8:
                                                            str4 = "DIALER_ANDROID";
                                                            break;
                                                        case 9:
                                                            str4 = "BUSINESS_VOICE_DEMO";
                                                            break;
                                                        case 10:
                                                            str4 = "STASH_WEB";
                                                            break;
                                                        case 11:
                                                            str4 = "GOOGLE_HOME_PRINCE";
                                                            break;
                                                        case 12:
                                                            str4 = "GOOGLE_HOME_ELAINE";
                                                            break;
                                                        case 13:
                                                        default:
                                                            str4 = "null";
                                                            break;
                                                        case 14:
                                                            str4 = "GMM";
                                                            break;
                                                        case 15:
                                                            str4 = "CHROMEOS";
                                                            break;
                                                        case 16:
                                                            str4 = "HULK_ONDEVICE_PERSONALIZATION";
                                                            break;
                                                        case 17:
                                                            str4 = "ANDROID_TV";
                                                            break;
                                                        case 18:
                                                            str4 = "ANDROID_THINGS_JASPER_IVY";
                                                            break;
                                                        case 19:
                                                            str4 = "ASSISTANT_AUTO_EMBEDDED";
                                                            break;
                                                        case 20:
                                                            str4 = "MARBLE_PROTOTYPE";
                                                            break;
                                                        case 21:
                                                            str4 = "GMS_CORE";
                                                            break;
                                                        case 22:
                                                            str4 = "GMM_IOS";
                                                            break;
                                                        case 23:
                                                            str4 = "MDD_OAUTH_SAMPLE";
                                                            break;
                                                        case 24:
                                                            str4 = "DUPLEX_RESPONSIVENESS_PROTOTYPE";
                                                            break;
                                                        case 25:
                                                            str4 = "EDORAS_DEV";
                                                            break;
                                                        case 26:
                                                            str4 = "EDORAS";
                                                            break;
                                                        case 27:
                                                            str4 = "TRANSLATE_MOBILE";
                                                            break;
                                                        case 28:
                                                            str4 = "TRANSLATE_MOBILE_DEV";
                                                            break;
                                                        case 29:
                                                            str4 = "IGA";
                                                            break;
                                                        case 30:
                                                            str4 = "IDENTITY_VAULT";
                                                            break;
                                                        case 31:
                                                            str4 = "WEBREF_DEMO_APP";
                                                            break;
                                                        case 32:
                                                            str4 = "HYPERGLIDE";
                                                            break;
                                                        case 33:
                                                            str4 = "LENS_STANDALONE";
                                                            break;
                                                        case 34:
                                                            str4 = "GOOGLE_APP_STANDALONE";
                                                            break;
                                                        case 35:
                                                            str4 = "GOOGLE_HOME_CHIRP";
                                                            break;
                                                        case 36:
                                                            str4 = "GPAC";
                                                            break;
                                                        case 37:
                                                            str4 = "GELLER_SAMPLE_ANDROID_APP";
                                                            break;
                                                        case 38:
                                                            str4 = "ANDROID_PROMOTIONAL_NOTIFICATIONS_APP";
                                                            break;
                                                        case Maneuver.TYPE_DESTINATION /* 39 */:
                                                            str4 = "GOOGLE_HOME_ESTELLE";
                                                            break;
                                                        case 40:
                                                            str4 = "ASSISTANT_ACCESSORIES_KIT_DEMO";
                                                            break;
                                                        case 41:
                                                            str4 = "PAS_PDS_DEMO_APP";
                                                            break;
                                                        case 42:
                                                            str4 = "ASSISTANT_ROUTINES_STANDALONE_APP";
                                                            break;
                                                        case 43:
                                                            str4 = "SCONE";
                                                            break;
                                                        case 44:
                                                            str4 = "PIXEL_DC_SERVICE";
                                                            break;
                                                        case 45:
                                                            str4 = "BUGLE_DEV";
                                                            break;
                                                        case 46:
                                                            str4 = "BUGLE_PROD";
                                                            break;
                                                        case 47:
                                                            str4 = "GOOGLE_PLAY_BOOKS_ANDROID_APP";
                                                            break;
                                                        case 48:
                                                            str4 = "BUGLE";
                                                            break;
                                                        case Maneuver.TYPE_FERRY_TRAIN_LEFT /* 49 */:
                                                            str4 = "FILES_BY_GOOGLE";
                                                            break;
                                                        case 50:
                                                            str4 = "GMM_DOGFOOD";
                                                            break;
                                                        case 51:
                                                            str4 = "ZONDA";
                                                            break;
                                                        case 52:
                                                            str4 = "PIXEL_MERLIN_DEV";
                                                            break;
                                                        case 53:
                                                            str4 = "INTEGRATION_TEST";
                                                            break;
                                                        case 54:
                                                            str4 = "KIKI_PERSONAL_CONTEXT";
                                                            break;
                                                        case 55:
                                                            str4 = "PIXEL_HEALTH";
                                                            break;
                                                        case 56:
                                                            str4 = "EILISH";
                                                            break;
                                                        case 57:
                                                            str4 = "PIXEL_SUBZERO";
                                                            break;
                                                        case 58:
                                                            str4 = "PIXEL_SUPPORT_CAVALRY";
                                                            break;
                                                        case 59:
                                                            str4 = "SBG_MODEL_DOWNLOAD";
                                                            break;
                                                        case 60:
                                                            str4 = "GOOGLE_WALLET_APP";
                                                            break;
                                                    }
                                                    if (!str4.equals(context.getPackageName())) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            ekgpVarC22 = ekgpVar2;
                            z = z3;
                        }
                    }
                    return eika.j(drdiVar.c(str, str2, str3, null, drdi.b(ekhvVar22.g(), drds.a(drdiVar.f, null)), ewvnVar, i, 4, true), new ejvr() { // from class: drdd
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj2) {
                            ekrg ekrgVar = drdi.a;
                            ekgi ekgiVar3 = new ekgi();
                            ekgiVar3.g(ekgpVar);
                            ekgiVar3.g((ekgp) obj2);
                            return ekgiVar3.c();
                        }
                    }, drdiVar.j);
                } catch (evtj | ExecutionException e4) {
                    throw new GellerException(10, "Unable to parse GellerClientConfig for required corpora.", e4);
                }
            }
        }, this.j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ListenableFuture c(String str, String str2, String str3, String str4, final ekhx ekhxVar, ewvn ewvnVar, int i, int i2, boolean z) {
        ListenableFuture listenableFutureF;
        final HashMap map = new HashMap();
        ekqg ekqgVarListIterator = ekhxVar.listIterator();
        while (ekqgVarListIterator.hasNext()) {
            map.put((ewut) ekqgVarListIterator.next(), ejxm.c(this.p));
        }
        ejwi ejwiVar = this.c;
        if (ejwiVar.g() && ejwk.c(str)) {
            return eork.h(new IllegalArgumentException("Empty auth token"));
        }
        if (!ejwiVar.g() && ejwk.c(str3)) {
            return eork.h(new IllegalArgumentException("Empty api key"));
        }
        if (ekhxVar.isEmpty()) {
            return eork.i(ekoj.a);
        }
        HashSet hashSet = new HashSet();
        synchronized (this.k) {
            TreeSet treeSet = new TreeSet();
            ekqg ekqgVarListIterator2 = ekhxVar.listIterator();
            while (ekqgVarListIterator2.hasNext()) {
                ewut ewutVar = (ewut) ekqgVarListIterator2.next();
                Map map2 = this.m;
                if (map2.containsKey(ewutVar)) {
                    ((ekrd) ((ekrd) a.h()).h("com/google/android/libraries/geller/gellersync/GellerSyncSchedulerImpl", "scheduleSyncInternal", 500, "GellerSyncSchedulerImpl.java")).t("Returning existing pending sync for corpus: %s", ewutVar.name());
                    hashSet.add((ListenableFuture) map2.get(ewutVar));
                } else if (this.l.containsKey(ewutVar)) {
                    ((ekrd) ((ekrd) a.h()).h("com/google/android/libraries/geller/gellersync/GellerSyncSchedulerImpl", "scheduleSyncInternal", 506, "GellerSyncSchedulerImpl.java")).t("Scheduling a pending batch sync for corpus: %s", ewutVar.name());
                    ewui ewuiVar = (ewui) ewuj.b.createBuilder();
                    ewuiVar.copyOnWrite();
                    ewuj ewujVar = (ewuj) ewuiVar.instance;
                    ewutVar.getClass();
                    ewujVar.a();
                    ewujVar.d.h(ewutVar.dC);
                    ewuiVar.copyOnWrite();
                    ewuj ewujVar2 = (ewuj) ewuiVar.instance;
                    ewujVar2.f = ewvnVar.h;
                    ewujVar2.c |= 2;
                    ewuiVar.copyOnWrite();
                    ewuj ewujVar3 = (ewuj) ewuiVar.instance;
                    ewujVar3.g = i - 1;
                    ewujVar3.c |= 4;
                    ewuiVar.copyOnWrite();
                    ewuj ewujVar4 = (ewuj) ewuiVar.instance;
                    ewujVar4.h = i2 - 1;
                    ewujVar4.c |= 8;
                    ewuiVar.copyOnWrite();
                    ewuj ewujVar5 = (ewuj) ewuiVar.instance;
                    ewujVar5.c |= 16;
                    ewujVar5.i = z;
                    String strB = ejwk.b(str);
                    ewuiVar.copyOnWrite();
                    ewuj ewujVar6 = (ewuj) ewuiVar.instance;
                    ewujVar6.c |= 32;
                    ewujVar6.j = strB;
                    String strB2 = ejwk.b(str2);
                    ewuiVar.copyOnWrite();
                    ewuj ewujVar7 = (ewuj) ewuiVar.instance;
                    ewujVar7.c |= 64;
                    ewujVar7.k = strB2;
                    String strB3 = ejwk.b(str3);
                    ewuiVar.copyOnWrite();
                    ewuj ewujVar8 = (ewuj) ewuiVar.instance;
                    ewujVar8.c |= 128;
                    ewujVar8.l = strB3;
                    if (str4 != null) {
                        ewuiVar.copyOnWrite();
                        ewuj ewujVar9 = (ewuj) ewuiVar.instance;
                        ewujVar9.c |= 1;
                        ewujVar9.e = str4;
                    }
                    ListenableFuture listenableFutureE = e((ewuj) ewuiVar.build());
                    map2.put(ewutVar, listenableFutureE);
                    hashSet.add(listenableFutureE);
                } else {
                    treeSet.add(ewutVar);
                }
            }
            if (!treeSet.isEmpty()) {
                ewui ewuiVar2 = (ewui) ewuj.b.createBuilder();
                ewuiVar2.copyOnWrite();
                ewuj ewujVar10 = (ewuj) ewuiVar2.instance;
                ewujVar10.a();
                Iterator it = treeSet.iterator();
                while (it.hasNext()) {
                    ewujVar10.d.h(((ewut) it.next()).dC);
                }
                ewuiVar2.copyOnWrite();
                ewuj ewujVar11 = (ewuj) ewuiVar2.instance;
                ewujVar11.f = ewvnVar.h;
                ewujVar11.c |= 2;
                ewuiVar2.copyOnWrite();
                ewuj ewujVar12 = (ewuj) ewuiVar2.instance;
                ewujVar12.g = i - 1;
                ewujVar12.c |= 4;
                ewuiVar2.copyOnWrite();
                ewuj ewujVar13 = (ewuj) ewuiVar2.instance;
                ewujVar13.h = i2 - 1;
                ewujVar13.c |= 8;
                ewuiVar2.copyOnWrite();
                ewuj ewujVar14 = (ewuj) ewuiVar2.instance;
                ewujVar14.c |= 16;
                ewujVar14.i = z;
                String strB4 = ejwk.b(str);
                ewuiVar2.copyOnWrite();
                ewuj ewujVar15 = (ewuj) ewuiVar2.instance;
                ewujVar15.c |= 32;
                ewujVar15.j = strB4;
                String strB5 = ejwk.b(str2);
                ewuiVar2.copyOnWrite();
                ewuj ewujVar16 = (ewuj) ewuiVar2.instance;
                ewujVar16.c |= 64;
                ewujVar16.k = strB5;
                String strB6 = ejwk.b(str3);
                ewuiVar2.copyOnWrite();
                ewuj ewujVar17 = (ewuj) ewuiVar2.instance;
                ewujVar17.c |= 128;
                ewujVar17.l = strB6;
                if (str4 != null) {
                    ewuiVar2.copyOnWrite();
                    ewuj ewujVar18 = (ewuj) ewuiVar2.instance;
                    ewujVar18.c |= 1;
                    ewujVar18.e = str4;
                }
                hashSet.add(e((ewuj) ewuiVar2.build()));
            }
            listenableFutureF = eooq.f(eork.e(hashSet), eiid.a(new ejvr() { // from class: drde
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj) {
                    ekgi ekgiVar = new ekgi();
                    for (Map map3 : (List) obj) {
                        for (ewut ewutVar2 : map3.keySet()) {
                            ekhx ekhxVar2 = ekhxVar;
                            if (ekhxVar2.contains(ewutVar2)) {
                                Map map4 = map;
                                ekgiVar.i(ewutVar2, (drdm) map3.get(ewutVar2));
                                ejxm ejxmVar = (ejxm) map4.get(ewutVar2);
                                if (ejxmVar != null) {
                                    ejxmVar.a(TimeUnit.MILLISECONDS);
                                }
                            }
                        }
                    }
                    return ekgiVar.c();
                }
            }), this.j);
        }
        return listenableFutureF;
    }
}

package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import j$.util.DesugarCollections;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eghm extends egcd {
    private final eggp a;
    private final eggx b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eghm(eggp eggpVar, eggx eggxVar) {
        this.a = eggpVar;
        this.b = eggxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egcd
    public final ListenableFuture a(final efwo efwoVar) {
        final eghl eghlVar = (eghl) this.b;
        return eooq.g(eghlVar.a.a(), eiid.d(new eooz() { // from class: eghj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                final efwo efwoVar2 = efwoVar;
                eghw eghwVarB = eggp.b((eghr) obj, efwoVar2);
                int iA = egcv.a(eghwVarB.e);
                if (iA != 0 && iA == 2) {
                    return eork.i(null);
                }
                final eghl eghlVar2 = eghlVar;
                final egdc egdcVar = new egdc(efwoVar2, ((egdb) eghl.a(eghwVarB)).a);
                Set set = (Set) eghlVar2.c.b();
                ArrayList arrayList = new ArrayList(set.size());
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    try {
                        final egjh egjhVar = ((egjc) it.next()).a;
                        eosc eoscVar = egjhVar.a;
                        final efwo efwoVar3 = egdcVar.a;
                        arrayList.add(eoscVar.submit(new Runnable() { // from class: egjg
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.lang.Runnable
                            public final void run() {
                                String strB = egip.b(efwoVar3);
                                ekqg ekqgVarListIterator = egjhVar.b.a().listIterator();
                                while (ekqgVarListIterator.hasNext()) {
                                    File file = new File((File) ekqgVarListIterator.next(), strB);
                                    if (file.exists() && !file.setWritable(true, true)) {
                                        throw new RuntimeException("Could not make data dir writable.");
                                    }
                                }
                            }
                        }));
                    } catch (Exception e) {
                        arrayList.add(eork.h(e));
                    }
                }
                eorg eorgVarC = eork.c(arrayList);
                eooy eooyVarC = eiid.c(new eooy() { // from class: eggy
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.eooy
                    public final ListenableFuture a() {
                        final efwo efwoVar4 = efwoVar2;
                        return eghlVar2.a.b(new ejvr() { // from class: eghb
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.ejvr
                            public final Object apply(Object obj2) {
                                eghq eghqVar = (eghq) ((eghr) obj2).toBuilder();
                                efwo efwoVar5 = efwoVar4;
                                int iA2 = efwoVar5.a();
                                Map mapUnmodifiableMap = DesugarCollections.unmodifiableMap(((eghr) eghqVar.instance).d);
                                Integer numValueOf = Integer.valueOf(iA2);
                                if (!mapUnmodifiableMap.containsKey(numValueOf)) {
                                    throw new IllegalArgumentException();
                                }
                                eghv eghvVar = (eghv) ((eghw) mapUnmodifiableMap.get(numValueOf)).toBuilder();
                                eghvVar.copyOnWrite();
                                eghw eghwVar = (eghw) eghvVar.instance;
                                eghwVar.e = 1;
                                eghwVar.b |= 4;
                                eghqVar.a(efwoVar5.a(), (eghw) eghvVar.build());
                                return (eghr) eghqVar.build();
                            }
                        }, eoqg.a);
                    }
                });
                eoqg eoqgVar = eoqg.a;
                return eooq.g(eorgVarC.b(eooyVarC, eoqgVar), eiid.d(new eooz() { // from class: eggz
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.eooz
                    public final ListenableFuture a(Object obj2) {
                        final eghl eghlVar3 = eghlVar2;
                        Set set2 = (Set) eghlVar3.g.b();
                        final egbv egbvVar = egdcVar;
                        return eghl.c(egbvVar, set2).b(eiid.c(new eooy() { // from class: eghg
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.eooy
                            public final ListenableFuture a() {
                                return eghl.c(egbvVar, (Set) eghlVar3.d.b()).a(new Callable() { // from class: eghf
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.concurrent.Callable
                                    public final Object call() {
                                        return null;
                                    }
                                }, eoqg.a);
                            }
                        }), eoqg.a);
                    }
                }), eoqgVar);
            }
        }), eoqg.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egcd
    public final ListenableFuture b(String str, String str2) {
        eggp eggpVar = this.a;
        final String str3 = "pseudonymous";
        return eika.j(eggpVar.a.a(), new ejvr(str3, str3) { // from class: eggl
            public final /* synthetic */ String a = "pseudonymous";
            public final /* synthetic */ String b = "pseudonymous";

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                Iterator it = DesugarCollections.unmodifiableMap(((eghr) obj).d).values().iterator();
                while (true) {
                    String str4 = this.a;
                    if (!it.hasNext()) {
                        throw new egdj("No account is found for ".concat(str4));
                    }
                    eghw eghwVar = (eghw) it.next();
                    egbs egbsVar = eghwVar.d;
                    if (egbsVar == null) {
                        egbsVar = egbs.a;
                    }
                    if (egbsVar.k.equals(str4)) {
                        egbs egbsVar2 = eghwVar.d;
                        if (egbsVar2 == null) {
                            egbsVar2 = egbs.a;
                        }
                        if (egbsVar2.c.equals(this.b)) {
                            return efwo.b(eghwVar.c);
                        }
                    }
                }
            }
        }, eggpVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egcd
    public final ListenableFuture c(final efwo efwoVar) {
        return eika.j(this.a.a.a(), new ejvr() { // from class: eggm
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                return eggp.a(eggp.b((eghr) obj, efwoVar));
            }
        }, eoqg.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egcd
    public final ListenableFuture d() {
        eggp eggpVar = this.a;
        return eika.j(eggpVar.a.a(), new ejvr() { // from class: eggo
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                ekhv ekhvVar = new ekhv();
                Iterator it = DesugarCollections.unmodifiableMap(((eghr) obj).d).values().iterator();
                while (it.hasNext()) {
                    ekhvVar.c(efwo.b(((eghw) it.next()).c));
                }
                return ekhvVar.g();
            }
        }, eggpVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egcd
    public final ListenableFuture e() {
        eggp eggpVar = this.a;
        return eika.j(eggpVar.a.a(), new ejvr() { // from class: eggn
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                int i = ekgb.d;
                ekfw ekfwVar = new ekfw();
                Iterator it = DesugarCollections.unmodifiableMap(((eghr) obj).d).values().iterator();
                while (it.hasNext()) {
                    ekfwVar.h(eggp.a((eghw) it.next()));
                }
                return ekfwVar.g();
            }
        }, eggpVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egcd
    public final ListenableFuture f() {
        eggp eggpVar = this.a;
        return eika.j(eggpVar.a.a(), new ejvr() { // from class: eggh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                ekhv ekhvVar = new ekhv();
                for (eghw eghwVar : DesugarCollections.unmodifiableMap(((eghr) obj).d).values()) {
                    int iA = egcv.a(eghwVar.e);
                    if (iA != 0 && iA == 2) {
                        ekhvVar.c(efwo.b(eghwVar.c));
                    }
                }
                return ekhvVar.g();
            }
        }, eggpVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egcd
    public final ListenableFuture g() {
        eggp eggpVar = this.a;
        return eika.j(eggpVar.a.a(), new ejvr() { // from class: eggk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                int i = ekgb.d;
                ekfw ekfwVar = new ekfw();
                for (eghw eghwVar : DesugarCollections.unmodifiableMap(((eghr) obj).d).values()) {
                    int iA = egcv.a(eghwVar.e);
                    if (iA != 0 && iA == 2) {
                        ekfwVar.h(eggp.a(eghwVar));
                    }
                }
                return ekfwVar.g();
            }
        }, eggpVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egcd
    public final ListenableFuture h(final efwo efwoVar) {
        return eika.j(this.a.a.a(), new ejvr() { // from class: eggj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                int iA = egcv.a(eggp.b((eghr) obj, efwoVar).e);
                boolean z = false;
                if (iA != 0 && iA == 2) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        }, eoqg.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egcd
    public final ListenableFuture i() {
        return eika.j(this.a.a.a(), new ejvr() { // from class: eggi
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                return DesugarCollections.unmodifiableMap(((eghr) obj).d).keySet();
            }
        }, eoqg.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egcd
    public final egbe j(efwo efwoVar) {
        try {
            eggg egggVar = this.a.a;
            dqme dqmeVar = egggVar.c;
            final ecjh ecjhVar = egggVar.a;
            ecjhVar.getClass();
            return eggp.a(eggp.b((eghr) dqmeVar.b(new eooy() { // from class: eggd
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.eooy
                public final ListenableFuture a() {
                    return ecjhVar.a();
                }
            }), efwoVar));
        } catch (ExecutionException e) {
            throw new RuntimeException(e.getCause());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egcd
    public final ListenableFuture k(final Collection collection) {
        eieu eieuVarK = eiiy.k("Sync Accounts");
        eggx eggxVar = this.b;
        try {
            eiju eijuVarH = eiju.g(((eghl) eggxVar).d(((eghl) eggxVar).a, new ejvr() { // from class: eghd
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj) {
                    eghq eghqVar = (eghq) ((eghr) obj).toBuilder();
                    return new eghn(eghl.b(collection, eghqVar), (eghr) eghqVar.build());
                }
            })).i(new eghe((eghl) eggxVar), ((eghl) eggxVar).b).h(new ejvt(null), eoqg.a);
            eieuVarK.b(eijuVarH);
            eieuVarK.close();
            return eijuVarH;
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0069  */
    @Override // defpackage.egcd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ListenableFuture l(final Collection collection, final ekhx ekhxVar) {
        ejwl.a(!ekhxVar.isEmpty());
        ekqg ekqgVarListIterator = ekhxVar.listIterator();
        eggx eggxVar = this.b;
        while (ekqgVarListIterator.hasNext()) {
            ((String) ekqgVarListIterator.next()).getClass();
            ejwl.a(!r3.isEmpty());
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            egbs egbsVar = (egbs) it.next();
            boolean z = false;
            ejwl.a((egbsVar.b & 256) != 0);
            ejwl.a(1 == (egbsVar.b & 1));
            ejwl.a((egbsVar.b & 16) != 0);
            if (egbsVar.i) {
                int i = egbsVar.b;
                if ((i & 128) != 0 && (i & 1) != 0) {
                    z = true;
                }
            }
            ejwl.a(z);
            ejwl.i(ekhxVar.contains(egbsVar.k), "Unexpected account type provided! Accepted account types: %s, provided account type: %s", ekhxVar, egbsVar.k);
        }
        eieu eieuVarK = eiiy.k("Sync Accounts for Types");
        try {
            eiju eijuVarH = eiju.g(((eghl) eggxVar).d(((eghl) eggxVar).a, new ejvr() { // from class: eghc
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj) {
                    eghr eghrVar = (eghr) obj;
                    ekgi ekgiVar = new ekgi();
                    eghq eghqVar = (eghq) eghrVar.toBuilder();
                    eghqVar.copyOnWrite();
                    ((eghr) eghqVar.instance).a().clear();
                    for (Map.Entry entry : DesugarCollections.unmodifiableMap(eghrVar.d).entrySet()) {
                        egbs egbsVar2 = ((eghw) entry.getValue()).d;
                        if (egbsVar2 == null) {
                            egbsVar2 = egbs.a;
                        }
                        if (ekhxVar.contains(egbsVar2.k)) {
                            eghqVar.a(((Integer) entry.getKey()).intValue(), (eghw) entry.getValue());
                        } else {
                            ekgiVar.j(entry);
                        }
                    }
                    ekgp ekgpVarB = eghl.b(collection, eghqVar);
                    ekgp ekgpVarC = ekgiVar.c();
                    eghqVar.copyOnWrite();
                    ((eghr) eghqVar.instance).a().putAll(ekgpVarC);
                    return new eghn(ekgpVarB, (eghr) eghqVar.build());
                }
            })).i(new eghe((eghl) eggxVar), ((eghl) eggxVar).b).h(new ejvt(null), eoqg.a);
            eieuVarK.b(eijuVarH);
            eieuVarK.close();
            return eijuVarH;
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}

package defpackage;

import j$.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class avmg implements avlm {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/contacts/sync/workprofile/WorkProfileContactsSyncImpl");
    public final fcyh b;
    public final fcsu c;
    public final fcsu d;
    public final fcsu e;
    private final fcsu f;
    private final fcsu g;
    private final fcsu h;
    private final fcsu i;
    private final fcsu j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public avmg(fcyh fcyhVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8, fcsu fcsuVar9) {
        fcyhVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        fcsuVar7.getClass();
        fcsuVar9.getClass();
        this.b = fcyhVar;
        this.c = fcsuVar;
        this.d = fcsuVar2;
        this.f = fcsuVar4;
        this.e = fcsuVar5;
        this.g = fcsuVar6;
        this.h = fcsuVar7;
        this.i = fcsuVar8;
        this.j = fcsuVar9;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void j(Collection collection) {
        try {
            avkv avkvVar = (avkv) avkw.a.createBuilder();
            ArrayList arrayList = new ArrayList(fcva.p(collection, 10));
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                arrayList.add(avdq.a((avdp) it.next()));
            }
            avkvVar.a(arrayList);
            avkvVar.copyOnWrite();
            avkw avkwVar = (avkw) avkvVar.instance;
            avkwVar.f = avko.a(4);
            avkwVar.b = 4 | avkwVar.b;
            evsn evsnVarBuild = avkvVar.build();
            evsnVarBuild.getClass();
            ((avkx) this.g.b()).a((avkw) evsnVarBuild);
        } catch (Throwable th) {
            ekrw ekrwVarI = a.i();
            ekrwVarI.X(eksq.a, "BugleWorkContactsSync");
            ((ekrd) ((ekrd) ekrwVarI).g(th).h("com/google/android/apps/messaging/shared/contacts/sync/workprofile/WorkProfileContactsSyncImpl", "queueChangedContactsForRecipientSync", 193, "WorkProfileContactsSyncImpl.kt")).q("Failed to queue changes.");
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.avlm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        avlw avlwVar;
        eieu eieuVar;
        Throwable th;
        if (fcxyVar instanceof avlw) {
            avlwVar = (avlw) fcxyVar;
            int i = avlwVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                avlwVar.c = i - Integer.MIN_VALUE;
            } else {
                avlwVar = new avlw(this, fcxyVar);
            }
        }
        Object obj = avlwVar.a;
        Object obj2 = fcyl.a;
        int i2 = avlwVar.c;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eieuVar = avlwVar.d;
            try {
                fctl.b(obj);
                fczl.a(eieuVar, null);
                return fctx.a;
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    fczl.a(eieuVar, th);
                    throw th3;
                }
            }
        }
        fctl.b(obj);
        if (!eicg.b(avlwVar.u())) {
            throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
        }
        eieu eieuVarH = eiiy.h("WorkProfileContactsSyncImpl#syncFull");
        try {
            dzfh dzfhVar = avbv.u;
            fdap avlyVar = new avly(this, null);
            avlwVar.d = eieuVarH;
            avlwVar.c = 1;
            if (e(dzfhVar, avlyVar, avlwVar) == obj2) {
                return obj2;
            }
            eieuVar = eieuVarH;
            fczl.a(eieuVar, null);
            return fctx.a;
        } catch (Throwable th4) {
            eieuVar = eieuVarH;
            th = th4;
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.avlm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        avlz avlzVar;
        eieu eieuVar;
        Throwable th;
        if (fcxyVar instanceof avlz) {
            avlzVar = (avlz) fcxyVar;
            int i = avlzVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                avlzVar.c = i - Integer.MIN_VALUE;
            } else {
                avlzVar = new avlz(this, fcxyVar);
            }
        }
        Object obj = avlzVar.a;
        Object obj2 = fcyl.a;
        int i2 = avlzVar.c;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eieuVar = avlzVar.d;
            try {
                fctl.b(obj);
                fczl.a(eieuVar, null);
                return fctx.a;
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    fczl.a(eieuVar, th);
                    throw th3;
                }
            }
        }
        fctl.b(obj);
        if (!eicg.b(avlzVar.u())) {
            throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
        }
        eieu eieuVarH = eiiy.h("WorkProfileContactsSyncImpl#syncIncremental");
        try {
            dzfh dzfhVar = avbv.v;
            fdap avmbVar = new avmb(this, null);
            avlzVar.d = eieuVarH;
            avlzVar.c = 1;
            if (e(dzfhVar, avmbVar, avlzVar) == obj2) {
                return obj2;
            }
            eieuVar = eieuVarH;
            fczl.a(eieuVar, null);
            return fctx.a;
        } catch (Throwable th4) {
            eieuVar = eieuVarH;
            th = th4;
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.avlm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fcxy fcxyVar) throws Throwable {
        avmc avmcVar;
        eieu eieuVar;
        Throwable th;
        if (fcxyVar instanceof avmc) {
            avmcVar = (avmc) fcxyVar;
            int i = avmcVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                avmcVar.c = i - Integer.MIN_VALUE;
            } else {
                avmcVar = new avmc(this, fcxyVar);
            }
        }
        Object obj = avmcVar.a;
        Object obj2 = fcyl.a;
        int i2 = avmcVar.c;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eieuVar = avmcVar.d;
            try {
                fctl.b(obj);
                fczl.a(eieuVar, null);
                return fctx.a;
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    fczl.a(eieuVar, th);
                    throw th3;
                }
            }
        }
        fctl.b(obj);
        if (!eicg.b(avmcVar.u())) {
            throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
        }
        eieu eieuVarH = eiiy.h("WorkProfileContactsSyncImpl#syncDeleted");
        try {
            dzfh dzfhVar = avbv.w;
            fdap avmfVar = new avmf(this, null);
            avmcVar.d = eieuVarH;
            avmcVar.c = 1;
            if (e(dzfhVar, avmfVar, avmcVar) == obj2) {
                return obj2;
            }
            eieuVar = eieuVarH;
            fczl.a(eieuVar, null);
            return fctx.a;
        } catch (Throwable th4) {
            eieuVar = eieuVarH;
            th = th4;
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r6v5, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(Set set, fcxy fcxyVar) throws Throwable {
        avlt avltVar;
        Set set2;
        if (fcxyVar instanceof avlt) {
            avltVar = (avlt) fcxyVar;
            int i = avltVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                avltVar.d = i - Integer.MIN_VALUE;
            } else {
                avltVar = new avlt(this, fcxyVar);
            }
        }
        Object objO = avltVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = avltVar.d;
        try {
            if (i2 == 0) {
                fctl.b(objO);
                avdr avdrVar = (avdr) this.f.b();
                List listAo = fcva.ao(set);
                avltVar.a = set;
                avltVar.d = 1;
                objO = avdrVar.o(listAo, avltVar);
                set2 = set;
                if (objO == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj = avltVar.a;
                fctl.b(objO);
                set2 = obj;
            }
            List list = (List) objO;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : set2) {
                if (!list.contains(new Long(((Number) obj2).longValue()))) {
                    arrayList.add(obj2);
                }
            }
            return arrayList;
        } catch (Throwable th) {
            ekrw ekrwVarI = a.i();
            ekrwVarI.X(eksq.a, "BugleWorkContactsSync");
            ((ekrd) ((ekrd) ekrwVarI).g(th).h("com/google/android/apps/messaging/shared/contacts/sync/workprofile/WorkProfileContactsSyncImpl", "filterDeletedContacts", 119, "WorkProfileContactsSyncImpl.kt")).q("Failed to query for contact deletion");
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(dzfh dzfhVar, fdap fdapVar, fcxy fcxyVar) throws Throwable {
        avlu avluVar;
        dzua dzuaVar;
        Throwable th;
        dzub dzubVar;
        if (fcxyVar instanceof avlu) {
            avluVar = (avlu) fcxyVar;
            int i = avluVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                avluVar.c = i - Integer.MIN_VALUE;
            } else {
                avluVar = new avlu(this, fcxyVar);
            }
        }
        Object obj = avluVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = avluVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            dzub dzubVarD = ((dzuc) this.i.b()).d();
            dzuaVar = dzua.SUCCESS;
            try {
                avluVar.d = dzfhVar;
                avluVar.e = dzubVarD;
                avluVar.f = dzuaVar;
                avluVar.c = 1;
                if (fdapVar.invoke(avluVar) == fcylVar) {
                    return fcylVar;
                }
                dzubVar = dzubVarD;
                ((dzuc) this.i.b()).f(dzubVar, dzfhVar, null, dzuaVar);
                return fctx.a;
            } catch (Throwable th2) {
                th = th2;
                dzubVar = dzubVarD;
                dzuaVar = dzua.ERROR;
                throw th;
            }
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        dzua dzuaVar2 = avluVar.f;
        dzubVar = avluVar.e;
        dzfh dzfhVar2 = avluVar.d;
        try {
            fctl.b(obj);
            dzuaVar = dzuaVar2;
            dzfhVar = dzfhVar2;
            ((dzuc) this.i.b()).f(dzubVar, dzfhVar, null, dzuaVar);
            return fctx.a;
        } catch (Throwable th3) {
            th = th3;
            dzuaVar = dzuaVar2;
            dzfhVar = dzfhVar2;
            try {
                dzuaVar = dzua.ERROR;
                throw th;
            } catch (Throwable th4) {
                ((dzuc) this.i.b()).f(dzubVar, dzfhVar, null, dzuaVar);
                throw th4;
            }
        }
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(Instant instant, fcxy fcxyVar) throws Exception {
        avlv avlvVar;
        fdcg fdcgVar;
        avdp avdpVar;
        if (fcxyVar instanceof avlv) {
            avlvVar = (avlv) fcxyVar;
            int i = avlvVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                avlvVar.c = i - Integer.MIN_VALUE;
            } else {
                avlvVar = new avlv(this, fcxyVar);
            }
        }
        Object obj = avlvVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = avlvVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            fdcg fdcgVar2 = new fdcg();
            avdr avdrVar = (avdr) this.f.b();
            avlvVar.d = fdcgVar2;
            avlvVar.c = 1;
            Object objH = avdrVar.h(instant, avlvVar);
            if (objH == fcylVar) {
                return fcylVar;
            }
            obj = objH;
            fdcgVar = fdcgVar2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fdcgVar = avlvVar.d;
            fctl.b(obj);
        }
        AutoCloseable autoCloseable = (AutoCloseable) obj;
        try {
            aveg avegVar = (aveg) autoCloseable;
            ArrayList arrayList = new ArrayList();
            while (avegVar.hasNext()) {
                Object next = avegVar.next();
                if (arrayList.size() >= ((Number) this.e.b()).longValue() && ((avdpVar = (avdp) fcva.T(arrayList)) == null || ((avdp) next).b != avdpVar.b)) {
                    j(arrayList);
                    fdcgVar.a += arrayList.size();
                    arrayList.clear();
                }
                arrayList.add(next);
            }
            if (fcva.ay(arrayList)) {
                j(arrayList);
                fdcgVar.a += arrayList.size();
            }
            fdaa.a(autoCloseable, null);
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleWorkContactsSync");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/contacts/sync/workprofile/WorkProfileContactsSyncImpl", "syncContactsToRecipients", 179, "WorkProfileContactsSyncImpl.kt")).r("Queued %d contacts for change syncing.", fdcgVar.a);
            return new Integer(fdcgVar.a);
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object g(final Instant instant, final boolean z, fcxy fcxyVar) {
        Object objD = ((cmfo) this.d.b()).d(new fdap() { // from class: avls
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                avde avdeVar = (avde) obj;
                avdeVar.getClass();
                avda avdaVar = (avda) avdeVar.toBuilder();
                Instant instant2 = instant;
                evvp evvpVarB = evxd.b(instant2);
                avdaVar.copyOnWrite();
                avde avdeVar2 = (avde) avdaVar.instance;
                avdeVar2.h = evvpVarB;
                avdeVar2.b |= 16;
                if (z) {
                    evvp evvpVarB2 = evxd.b(instant2);
                    avdaVar.copyOnWrite();
                    avde avdeVar3 = (avde) avdaVar.instance;
                    avdeVar3.i = evvpVarB2;
                    avdeVar3.b |= 32;
                }
                evsn evsnVarBuild = avdaVar.build();
                evsnVarBuild.getClass();
                return (avde) evsnVarBuild;
            }
        }, fcxyVar);
        return objD == fcyl.a ? objD : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h(String str, int i) {
        ((ains) this.j.b()).e(str, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i(Collection collection) {
        try {
            Instant instantF = ((cogw) this.c.b()).f();
            avla avlaVar = (avla) avlb.a.createBuilder();
            ArrayList arrayList = new ArrayList(fcva.p(collection, 10));
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                long jLongValue = ((Number) it.next()).longValue();
                instantF.getClass();
                arrayList.add(avcz.a(new avcy(jLongValue, instantF)));
            }
            avlaVar.a(arrayList);
            avlaVar.copyOnWrite();
            avlb avlbVar = (avlb) avlaVar.instance;
            avlbVar.e = avll.a(4);
            avlbVar.b |= 1;
            evsn evsnVarBuild = avlaVar.build();
            evsnVarBuild.getClass();
            ((avlc) this.h.b()).a((avlb) evsnVarBuild);
        } catch (Throwable th) {
            ekrw ekrwVarI = a.i();
            ekrwVarI.X(eksq.a, "BugleWorkContactsSync");
            ((ekrd) ((ekrd) ekrwVarI).g(th).h("com/google/android/apps/messaging/shared/contacts/sync/workprofile/WorkProfileContactsSyncImpl", "queueDeletedContactsForRecipientSync", 210, "WorkProfileContactsSyncImpl.kt")).q("Failed to queue deletions.");
            throw th;
        }
    }
}

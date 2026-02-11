package defpackage;

import j$.time.Instant;
import j$.util.function.Function$CC;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class avjz implements avjo {
    public static final /* synthetic */ int e = 0;
    private static final eksp f = eksp.c("BugleContacts");
    public final cmfo a;
    public final avdm b;
    public final fcsu c;
    public final avlc d;
    private final fcyh g;
    private final fcyh h;
    private final cogw i;
    private final avdr j;
    private final fcsu k;
    private final fcsu l;
    private final fcsu m;
    private final fcsu n;
    private final fcsu o;
    private final fcsu p;
    private final fcsu q;
    private final fcsu r;
    private final fcsu s;
    private final byeq t;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public avjz(fcyh fcyhVar, fcyh fcyhVar2, cogw cogwVar, byeq byeqVar, cmfo cmfoVar, avdr avdrVar, avdm avdmVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, avlc avlcVar, fcsu fcsuVar8, fcsu fcsuVar9, fcsu fcsuVar10) {
        fcyhVar.getClass();
        fcyhVar2.getClass();
        cogwVar.getClass();
        byeqVar.getClass();
        cmfoVar.getClass();
        avdrVar.getClass();
        avdmVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        fcsuVar7.getClass();
        avlcVar.getClass();
        fcsuVar8.getClass();
        fcsuVar9.getClass();
        fcsuVar10.getClass();
        this.g = fcyhVar;
        this.h = fcyhVar2;
        this.i = cogwVar;
        this.t = byeqVar;
        this.a = cmfoVar;
        this.j = avdrVar;
        this.b = avdmVar;
        this.k = fcsuVar;
        this.l = fcsuVar2;
        this.c = fcsuVar3;
        this.m = fcsuVar4;
        this.n = fcsuVar5;
        this.o = fcsuVar6;
        this.p = fcsuVar7;
        this.d = avlcVar;
        this.q = fcsuVar8;
        this.r = fcsuVar9;
        this.s = fcsuVar10;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.avjo
    public final Object a(int i, fcxy fcxyVar) {
        Object objA = fdin.a(eicg.a(this.g), new avjy(null, this, i), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00cc, code lost:
    
        if (r10 == r1) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0108, code lost:
    
        if (r10 == r1) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(int i, final evvp evvpVar, dzub dzubVar, fcxy fcxyVar) throws Throwable {
        avju avjuVar;
        avco avcoVar;
        dzub dzubVar2;
        avgv avgvVar;
        if (fcxyVar instanceof avju) {
            avjuVar = (avju) fcxyVar;
            int i2 = avjuVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                avjuVar.d = i2 - Integer.MIN_VALUE;
            } else {
                avjuVar = new avju(this, fcxyVar);
            }
        }
        Object objD = avjuVar.b;
        fcyl fcylVar = fcyl.a;
        switch (avjuVar.d) {
            case 0:
                fctl.b(objD);
                eksl ekslVar = (eksl) f.h();
                Object objB = this.o.b();
                objB.getClass();
                ekslVar.v("Number of deleted contacts %d exceeds deletion limit %d. Deleting all rows and re-importing.", i, ((Number) objB).longValue());
                if (!((aqiw) this.r.b()).a()) {
                    avdm avdmVar = this.b;
                    avjuVar.a = evvpVar;
                    avjuVar.e = dzubVar;
                    avjuVar.d = 4;
                    if (avdmVar.a(avjuVar) != fcylVar) {
                        avgvVar = (avgv) this.m.b();
                        avjuVar.a = evvpVar;
                        avjuVar.e = dzubVar;
                        avjuVar.d = 5;
                        if (avgvVar.b(avjuVar) != fcylVar) {
                            dzubVar2 = dzubVar;
                            cmfo cmfoVar = this.a;
                            fdap fdapVar = new fdap() { // from class: avjr
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdap
                                public final Object invoke(Object obj) {
                                    avde avdeVar = (avde) obj;
                                    int i3 = avjz.e;
                                    avdeVar.getClass();
                                    avda avdaVar = (avda) avdeVar.toBuilder();
                                    avdaVar.copyOnWrite();
                                    avde avdeVar2 = (avde) avdaVar.instance;
                                    evvp evvpVar2 = evvpVar;
                                    evvpVar2.getClass();
                                    avdeVar2.f = evvpVar2;
                                    avdeVar2.b |= 4;
                                    evsn evsnVarBuild = avdaVar.build();
                                    evsnVarBuild.getClass();
                                    return (avde) evsnVarBuild;
                                }
                            };
                            avjuVar.a = dzubVar2;
                            avjuVar.e = null;
                            avjuVar.d = 6;
                            objD = cmfoVar.d(fdapVar, avjuVar);
                            break;
                        }
                    }
                } else {
                    avdm avdmVar2 = this.b;
                    avjuVar.a = evvpVar;
                    avjuVar.e = dzubVar;
                    avjuVar.d = 1;
                    if (avdmVar2.a(avjuVar) != fcylVar) {
                        avcoVar = (avco) this.s.b();
                        avjuVar.a = evvpVar;
                        avjuVar.e = dzubVar;
                        avjuVar.d = 2;
                        if (avcoVar.e(avjuVar) != fcylVar) {
                            dzubVar2 = dzubVar;
                            cmfo cmfoVar2 = this.a;
                            fdap fdapVar2 = new fdap() { // from class: avjq
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdap
                                public final Object invoke(Object obj) {
                                    avde avdeVar = (avde) obj;
                                    int i3 = avjz.e;
                                    avdeVar.getClass();
                                    avda avdaVar = (avda) avdeVar.toBuilder();
                                    avdaVar.copyOnWrite();
                                    avde avdeVar2 = (avde) avdaVar.instance;
                                    evvp evvpVar2 = evvpVar;
                                    evvpVar2.getClass();
                                    avdeVar2.f = evvpVar2;
                                    avdeVar2.b |= 4;
                                    evsn evsnVarBuild = avdaVar.build();
                                    evsnVarBuild.getClass();
                                    return (avde) evsnVarBuild;
                                }
                            };
                            avjuVar.a = dzubVar2;
                            avjuVar.e = null;
                            avjuVar.d = 3;
                            objD = cmfoVar2.d(fdapVar2, avjuVar);
                            break;
                        }
                    }
                }
                return fcylVar;
            case 1:
                dzubVar = avjuVar.e;
                evvpVar = (evvp) avjuVar.a;
                fctl.b(objD);
                avcoVar = (avco) this.s.b();
                avjuVar.a = evvpVar;
                avjuVar.e = dzubVar;
                avjuVar.d = 2;
                if (avcoVar.e(avjuVar) != fcylVar) {
                }
                return fcylVar;
            case 2:
                dzubVar2 = avjuVar.e;
                evvpVar = (evvp) avjuVar.a;
                fctl.b(objD);
                cmfo cmfoVar22 = this.a;
                fdap fdapVar22 = new fdap() { // from class: avjq
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj) {
                        avde avdeVar = (avde) obj;
                        int i3 = avjz.e;
                        avdeVar.getClass();
                        avda avdaVar = (avda) avdeVar.toBuilder();
                        avdaVar.copyOnWrite();
                        avde avdeVar2 = (avde) avdaVar.instance;
                        evvp evvpVar2 = evvpVar;
                        evvpVar2.getClass();
                        avdeVar2.f = evvpVar2;
                        avdeVar2.b |= 4;
                        evsn evsnVarBuild = avdaVar.build();
                        evsnVarBuild.getClass();
                        return (avde) evsnVarBuild;
                    }
                };
                avjuVar.a = dzubVar2;
                avjuVar.e = null;
                avjuVar.d = 3;
                objD = cmfoVar22.d(fdapVar22, avjuVar);
                break;
            case 3:
                dzubVar2 = (dzub) avjuVar.a;
                fctl.b(objD);
                ((ajfo) this.k.b()).g(dzubVar2, avbv.j);
                return fctx.a;
            case 4:
                dzubVar = avjuVar.e;
                evvpVar = (evvp) avjuVar.a;
                fctl.b(objD);
                avgvVar = (avgv) this.m.b();
                avjuVar.a = evvpVar;
                avjuVar.e = dzubVar;
                avjuVar.d = 5;
                if (avgvVar.b(avjuVar) != fcylVar) {
                }
                return fcylVar;
            case 5:
                dzubVar2 = avjuVar.e;
                evvpVar = (evvp) avjuVar.a;
                fctl.b(objD);
                cmfo cmfoVar3 = this.a;
                fdap fdapVar3 = new fdap() { // from class: avjr
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj) {
                        avde avdeVar = (avde) obj;
                        int i3 = avjz.e;
                        avdeVar.getClass();
                        avda avdaVar = (avda) avdeVar.toBuilder();
                        avdaVar.copyOnWrite();
                        avde avdeVar2 = (avde) avdaVar.instance;
                        evvp evvpVar2 = evvpVar;
                        evvpVar2.getClass();
                        avdeVar2.f = evvpVar2;
                        avdeVar2.b |= 4;
                        evsn evsnVarBuild = avdaVar.build();
                        evsnVarBuild.getClass();
                        return (avde) evsnVarBuild;
                    }
                };
                avjuVar.a = dzubVar2;
                avjuVar.e = null;
                avjuVar.d = 6;
                objD = cmfoVar3.d(fdapVar3, avjuVar);
                break;
            case 6:
                dzubVar2 = (dzub) avjuVar.a;
                fctl.b(objD);
                ((ajfo) this.k.b()).g(dzubVar2, avbv.j);
                return fctx.a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(int i, fcxy fcxyVar) throws Throwable {
        avjv avjvVar;
        Throwable th;
        eieu eieuVar;
        if (fcxyVar instanceof avjv) {
            avjvVar = (avjv) fcxyVar;
            int i2 = avjvVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                avjvVar.c = i2 - Integer.MIN_VALUE;
            } else {
                avjvVar = new avjv(this, fcxyVar);
            }
        }
        Object obj = avjvVar.a;
        Object obj2 = fcyl.a;
        int i3 = avjvVar.c;
        if (i3 == 0) {
            fctl.b(obj);
            eieu eieuVarH = eiiy.h("DeletedContactsSync#sync");
            try {
                ((eksl) f.e()).q("Syncing deleted contacts");
                Object objB = this.c.b();
                objB.getClass();
                avbu.b((ains) objB, 2);
                avjvVar.d = eieuVarH;
                avjvVar.c = 1;
                if (d(i, avjvVar) == obj2) {
                    return obj2;
                }
                eieuVar = eieuVarH;
                fczl.a(eieuVar, null);
                return fctx.a;
            } catch (Throwable th2) {
                th = th2;
                eieuVar = eieuVarH;
                Object objB2 = this.c.b();
                objB2.getClass();
                avbu.b((ains) objB2, 4);
                throw th;
            }
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        eieuVar = avjvVar.d;
        try {
            fctl.b(obj);
            fczl.a(eieuVar, null);
            return fctx.a;
        } catch (Throwable th3) {
            th = th3;
            try {
                Object objB22 = this.c.b();
                objB22.getClass();
                avbu.b((ains) objB22, 4);
                throw th;
            } finally {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x010f, code lost:
    
        if (b(r1, r4, r14, r2) == r3) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x02ab, code lost:
    
        if (defpackage.fdin.a(r4, r5, r2) != r3) goto L91;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0129 A[PHI: r1 r4 r10 r14 r15
      0x0129: PHI (r1v20 java.lang.Object) = (r1v18 java.lang.Object), (r1v1 java.lang.Object) binds: [B:35:0x0127, B:14:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x0129: PHI (r4v11 evvp) = (r4v8 evvp), (r4v17 evvp) binds: [B:35:0x0127, B:14:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x0129: PHI (r10v9 int) = (r10v5 int), (r10v10 int) binds: [B:35:0x0127, B:14:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x0129: PHI (r14v5 dzub) = (r14v3 dzub), (r14v7 dzub) binds: [B:35:0x0127, B:14:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x0129: PHI (r15v7 int) = (r15v5 int), (r15v8 int) binds: [B:35:0x0127, B:14:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0141 A[LOOP:1: B:37:0x013b->B:39:0x0141, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x024c A[LOOP:0: B:73:0x0246->B:75:0x024c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(int i, fcxy fcxyVar) throws Throwable {
        avjx avjxVar;
        int i2;
        dzub dzubVar;
        evvp evvpVar;
        final evvp evvpVarC;
        Object objM;
        Instant instant;
        int i3;
        int i4;
        List list;
        Iterator it;
        eiju eijuVarB;
        List list2;
        Iterator it2;
        dzfh dzfhVar;
        dzfh dzfhVar2;
        if (fcxyVar instanceof avjx) {
            avjxVar = (avjx) fcxyVar;
            int i5 = avjxVar.e;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                avjxVar.e = i5 - Integer.MIN_VALUE;
            } else {
                avjxVar = new avjx(this, fcxyVar);
            }
        }
        Object objN = avjxVar.c;
        Object obj = fcyl.a;
        int i6 = 5;
        switch (avjxVar.e) {
            case 0:
                fctl.b(objN);
                dzub dzubVarA = ((ajfo) this.k.b()).a();
                eiju eijuVarH = this.a.h();
                i2 = i;
                avjxVar.g = i2;
                avjxVar.f = dzubVarA;
                avjxVar.e = 1;
                Object objC = fdxs.c(eijuVarH, avjxVar);
                if (objC != obj) {
                    dzubVar = dzubVarA;
                    objN = objC;
                    evvpVar = ((avde) objN).f;
                    if (evvpVar == null) {
                        evvpVar = evvp.a;
                    }
                    Instant instantOfEpochMilli = Instant.ofEpochMilli(evxc.a(evvpVar));
                    evvpVarC = evxc.c(this.i.f().toEpochMilli());
                    avdr avdrVar = this.j;
                    instantOfEpochMilli.getClass();
                    avjxVar.g = i2;
                    avjxVar.f = dzubVar;
                    avjxVar.a = instantOfEpochMilli;
                    avjxVar.b = evvpVarC;
                    avjxVar.e = 2;
                    objM = avdrVar.m(instantOfEpochMilli, avjxVar);
                    if (objM != obj) {
                        int i7 = i2;
                        instant = instantOfEpochMilli;
                        objN = objM;
                        i3 = i7;
                        int iIntValue = ((Number) objN).intValue();
                        if (!((Boolean) this.n.b()).booleanValue() && iIntValue > ((Number) this.o.b()).longValue()) {
                            evvpVarC.getClass();
                            dzubVar.getClass();
                            avjxVar.g = 0;
                            avjxVar.f = null;
                            avjxVar.a = null;
                            avjxVar.b = null;
                            avjxVar.e = 3;
                            break;
                        } else {
                            avdr avdrVar2 = this.j;
                            instant.getClass();
                            avjxVar.g = i3;
                            avjxVar.f = dzubVar;
                            avjxVar.a = evvpVarC;
                            avjxVar.b = null;
                            i4 = 4;
                            avjxVar.e = 4;
                            objN = avdrVar2.n(instant, avjxVar);
                            if (objN != obj) {
                                list = (List) objN;
                                final ArrayList arrayList = new ArrayList(fcva.p(list, 10));
                                for (it = list.iterator(); it.hasNext(); it = it) {
                                    arrayList.add(new Long(((avcy) it.next()).a));
                                }
                                ((ains) this.l.b()).e("Bugle.Contacts.Sync.DeletedContacts.Count", arrayList.size());
                                ((eksl) f.h()).r("Number of deleted contacts: %s", arrayList.size());
                                eijuVarB = this.t.b("DeletedContactsSync#sync", new Runnable() { // from class: avjp
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
                                    @Override // java.lang.Runnable
                                    public final void run() throws IOException {
                                        int iD;
                                        eieu eieuVarH = eiiy.h("ContactsSyncDataService#deleteContacts");
                                        try {
                                            boolean zBooleanValue = ((Boolean) avbs.k.e()).booleanValue();
                                            final List list3 = arrayList;
                                            if (zBooleanValue) {
                                                Object objE = avbs.l.e();
                                                objE.getClass();
                                                iD = 0;
                                                for (final List list4 : fcva.aa(list3, ((Number) objE).intValue())) {
                                                    String[] strArr = bnfe.a;
                                                    bnet bnetVar = new bnet();
                                                    bnetVar.f("deleteContactsBlocking");
                                                    bnetVar.a(new Function() { // from class: avdj
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // java.util.function.Function
                                                        /* renamed from: andThen */
                                                        public final /* synthetic */ Function mo536andThen(Function function) {
                                                            return Function$CC.$default$andThen(this, function);
                                                        }

                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // java.util.function.Function
                                                        public final Object apply(Object obj2) {
                                                            bnfd bnfdVar = (bnfd) obj2;
                                                            bnfdVar.b(list4);
                                                            return bnfdVar;
                                                        }

                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        public final /* synthetic */ Function compose(Function function) {
                                                            return Function$CC.$default$compose(this, function);
                                                        }
                                                    });
                                                    iD += bnetVar.d();
                                                }
                                            } else {
                                                String[] strArr2 = bnfe.a;
                                                bnet bnetVar2 = new bnet();
                                                bnetVar2.f("deleteContactsBlocking");
                                                bnetVar2.a(new Function() { // from class: avdk
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // java.util.function.Function
                                                    /* renamed from: andThen */
                                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                                        return Function$CC.$default$andThen(this, function);
                                                    }

                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // java.util.function.Function
                                                    public final Object apply(Object obj2) {
                                                        bnfd bnfdVar = (bnfd) obj2;
                                                        bnfdVar.b(list3);
                                                        return bnfdVar;
                                                    }

                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    public final /* synthetic */ Function compose(Function function) {
                                                        return Function$CC.$default$compose(this, function);
                                                    }
                                                });
                                                iD = bnetVar2.d();
                                            }
                                            avjz avjzVar = this.a;
                                            fczl.a(eieuVarH, null);
                                            int size = list3.size() - iD;
                                            if (size > 0) {
                                                ((ains) avjzVar.c.b()).e("Bugle.Contacts.Sync.DeletedNotFound.Count", size);
                                            }
                                            final evvp evvpVar2 = evvpVarC;
                                            cmfo cmfoVar = avjzVar.a;
                                            final fdap fdapVar = new fdap() { // from class: avjs
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.fdap
                                                public final Object invoke(Object obj2) {
                                                    int i8 = avjz.e;
                                                    avda avdaVar = (avda) ((avde) obj2).toBuilder();
                                                    avdaVar.copyOnWrite();
                                                    avde avdeVar = (avde) avdaVar.instance;
                                                    evvp evvpVar3 = evvpVar2;
                                                    evvpVar3.getClass();
                                                    avdeVar.f = evvpVar3;
                                                    avdeVar.b |= 4;
                                                    return (avde) avdaVar.build();
                                                }
                                            };
                                            cmfoVar.m(new ejvr() { // from class: avjt
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.ejvr
                                                public final Object apply(Object obj2) {
                                                    int i8 = avjz.e;
                                                    return fdapVar.invoke(obj2);
                                                }
                                            });
                                        } catch (Throwable th) {
                                            try {
                                                throw th;
                                            } catch (Throwable th2) {
                                                fczl.a(eieuVarH, th);
                                                throw th2;
                                            }
                                        }
                                    }
                                });
                                eijuVarB.getClass();
                                avjxVar.g = i3;
                                avjxVar.f = dzubVar;
                                avjxVar.a = list;
                                avjxVar.b = arrayList;
                                avjxVar.e = 5;
                                if (fdxs.c(eijuVarB, avjxVar) != obj) {
                                    list2 = arrayList;
                                    ((ajfo) this.k.b()).g(dzubVar, avbv.j);
                                    if (!list.isEmpty()) {
                                        int i8 = i3 - 1;
                                        if (i3 == 0) {
                                            throw null;
                                        }
                                        if (i8 == 1) {
                                            dzfhVar = avbv.q;
                                        } else if (i8 != 2) {
                                            ((eksl) f.h()).t("Trigger source of %s will not have its sync duration logged.", i3 != 1 ? i3 != 2 ? i3 != 3 ? "FORCED" : "WORKER" : "OBSERVER" : "UNSPECIFIED");
                                            dzfhVar2 = null;
                                            if (dzfhVar2 != null) {
                                                long epochMilli = this.i.f().toEpochMilli();
                                                long epochMilli2 = avcz.b(list).toEpochMilli();
                                                if (epochMilli2 <= epochMilli) {
                                                    ((dztw) this.q.b()).b(dzfhVar2, epochMilli2, epochMilli, dzua.SUCCESS);
                                                } else {
                                                    ((eksl) f.j()).t("Invalid duration for %s", dzfhVar2.a);
                                                }
                                            }
                                        } else {
                                            dzfhVar = avbv.s;
                                        }
                                        dzfhVar2 = dzfhVar;
                                        if (dzfhVar2 != null) {
                                        }
                                    }
                                    if (((Boolean) this.p.b()).booleanValue() && !list2.isEmpty()) {
                                        int i9 = i3 - 1;
                                        avla avlaVar = (avla) avlb.a.createBuilder();
                                        ArrayList arrayList2 = new ArrayList(fcva.p(list, 10));
                                        it2 = list.iterator();
                                        while (it2.hasNext()) {
                                            arrayList2.add(avcz.a((avcy) it2.next()));
                                        }
                                        avlaVar.a(arrayList2);
                                        if (i3 != 0) {
                                            throw null;
                                        }
                                        if (i9 == 0) {
                                            i6 = 2;
                                        } else if (i9 == 1) {
                                            i6 = 3;
                                        } else if (i9 == 2) {
                                            i6 = i4;
                                        } else if (i9 != 3) {
                                            throw new fctg();
                                        }
                                        avlaVar.copyOnWrite();
                                        avlb avlbVar = (avlb) avlaVar.instance;
                                        avlbVar.e = avll.a(i6);
                                        avlbVar.b |= 1;
                                        evsn evsnVarBuild = avlaVar.build();
                                        evsnVarBuild.getClass();
                                        fcyh fcyhVarA = eicg.a(this.h);
                                        avjw avjwVar = new avjw(null, this, (avlb) evsnVarBuild);
                                        avjxVar.g = 0;
                                        avjxVar.f = null;
                                        avjxVar.a = null;
                                        avjxVar.b = null;
                                        avjxVar.e = 6;
                                        break;
                                    }
                                    return fctx.a;
                                }
                            }
                        }
                    }
                }
                return obj;
            case 1:
                dzub dzubVar2 = avjxVar.f;
                i2 = avjxVar.g;
                fctl.b(objN);
                dzubVar = dzubVar2;
                evvpVar = ((avde) objN).f;
                if (evvpVar == null) {
                }
                Instant instantOfEpochMilli2 = Instant.ofEpochMilli(evxc.a(evvpVar));
                evvpVarC = evxc.c(this.i.f().toEpochMilli());
                avdr avdrVar3 = this.j;
                instantOfEpochMilli2.getClass();
                avjxVar.g = i2;
                avjxVar.f = dzubVar;
                avjxVar.a = instantOfEpochMilli2;
                avjxVar.b = evvpVarC;
                avjxVar.e = 2;
                objM = avdrVar3.m(instantOfEpochMilli2, avjxVar);
                if (objM != obj) {
                }
                return obj;
            case 2:
                evvpVarC = (evvp) avjxVar.b;
                instant = (Instant) avjxVar.a;
                dzubVar = avjxVar.f;
                i3 = avjxVar.g;
                fctl.b(objN);
                int iIntValue2 = ((Number) objN).intValue();
                if (!((Boolean) this.n.b()).booleanValue()) {
                    avdr avdrVar22 = this.j;
                    instant.getClass();
                    avjxVar.g = i3;
                    avjxVar.f = dzubVar;
                    avjxVar.a = evvpVarC;
                    avjxVar.b = null;
                    i4 = 4;
                    avjxVar.e = 4;
                    objN = avdrVar22.n(instant, avjxVar);
                    if (objN != obj) {
                    }
                    return obj;
                }
                return fctx.a;
            case 3:
                fctl.b(objN);
                return fctx.a;
            case 4:
                evvpVarC = (evvp) avjxVar.a;
                dzub dzubVar3 = avjxVar.f;
                int i10 = avjxVar.g;
                fctl.b(objN);
                i3 = i10;
                i4 = 4;
                dzubVar = dzubVar3;
                list = (List) objN;
                final List arrayList3 = new ArrayList(fcva.p(list, 10));
                while (it.hasNext()) {
                }
                ((ains) this.l.b()).e("Bugle.Contacts.Sync.DeletedContacts.Count", arrayList3.size());
                ((eksl) f.h()).r("Number of deleted contacts: %s", arrayList3.size());
                eijuVarB = this.t.b("DeletedContactsSync#sync", new Runnable() { // from class: avjp
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
                    @Override // java.lang.Runnable
                    public final void run() throws IOException {
                        int iD;
                        eieu eieuVarH = eiiy.h("ContactsSyncDataService#deleteContacts");
                        try {
                            boolean zBooleanValue = ((Boolean) avbs.k.e()).booleanValue();
                            final List list3 = arrayList3;
                            if (zBooleanValue) {
                                Object objE = avbs.l.e();
                                objE.getClass();
                                iD = 0;
                                for (final List list4 : fcva.aa(list3, ((Number) objE).intValue())) {
                                    String[] strArr = bnfe.a;
                                    bnet bnetVar = new bnet();
                                    bnetVar.f("deleteContactsBlocking");
                                    bnetVar.a(new Function() { // from class: avdj
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Function
                                        /* renamed from: andThen */
                                        public final /* synthetic */ Function mo536andThen(Function function) {
                                            return Function$CC.$default$andThen(this, function);
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Function
                                        public final Object apply(Object obj2) {
                                            bnfd bnfdVar = (bnfd) obj2;
                                            bnfdVar.b(list4);
                                            return bnfdVar;
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        public final /* synthetic */ Function compose(Function function) {
                                            return Function$CC.$default$compose(this, function);
                                        }
                                    });
                                    iD += bnetVar.d();
                                }
                            } else {
                                String[] strArr2 = bnfe.a;
                                bnet bnetVar2 = new bnet();
                                bnetVar2.f("deleteContactsBlocking");
                                bnetVar2.a(new Function() { // from class: avdk
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj2) {
                                        bnfd bnfdVar = (bnfd) obj2;
                                        bnfdVar.b(list3);
                                        return bnfdVar;
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                });
                                iD = bnetVar2.d();
                            }
                            avjz avjzVar = this.a;
                            fczl.a(eieuVarH, null);
                            int size = list3.size() - iD;
                            if (size > 0) {
                                ((ains) avjzVar.c.b()).e("Bugle.Contacts.Sync.DeletedNotFound.Count", size);
                            }
                            final evvp evvpVar2 = evvpVarC;
                            cmfo cmfoVar = avjzVar.a;
                            final fdap fdapVar = new fdap() { // from class: avjs
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdap
                                public final Object invoke(Object obj2) {
                                    int i82 = avjz.e;
                                    avda avdaVar = (avda) ((avde) obj2).toBuilder();
                                    avdaVar.copyOnWrite();
                                    avde avdeVar = (avde) avdaVar.instance;
                                    evvp evvpVar3 = evvpVar2;
                                    evvpVar3.getClass();
                                    avdeVar.f = evvpVar3;
                                    avdeVar.b |= 4;
                                    return (avde) avdaVar.build();
                                }
                            };
                            cmfoVar.m(new ejvr() { // from class: avjt
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejvr
                                public final Object apply(Object obj2) {
                                    int i82 = avjz.e;
                                    return fdapVar.invoke(obj2);
                                }
                            });
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                fczl.a(eieuVarH, th);
                                throw th2;
                            }
                        }
                    }
                });
                eijuVarB.getClass();
                avjxVar.g = i3;
                avjxVar.f = dzubVar;
                avjxVar.a = list;
                avjxVar.b = arrayList3;
                avjxVar.e = 5;
                if (fdxs.c(eijuVarB, avjxVar) != obj) {
                }
                return obj;
            case 5:
                list2 = (List) avjxVar.b;
                list = (List) avjxVar.a;
                dzubVar = avjxVar.f;
                i3 = avjxVar.g;
                fctl.b(objN);
                i4 = 4;
                ((ajfo) this.k.b()).g(dzubVar, avbv.j);
                if (!list.isEmpty()) {
                }
                if (((Boolean) this.p.b()).booleanValue()) {
                    int i92 = i3 - 1;
                    avla avlaVar2 = (avla) avlb.a.createBuilder();
                    ArrayList arrayList22 = new ArrayList(fcva.p(list, 10));
                    it2 = list.iterator();
                    while (it2.hasNext()) {
                    }
                    avlaVar2.a(arrayList22);
                    if (i3 != 0) {
                    }
                    break;
                }
                return fctx.a;
            case 6:
                fctl.b(objN);
                ((eksl) f.h()).q("Enqueued contacts for ContactRecipientDeletedSync");
                return fctx.a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}

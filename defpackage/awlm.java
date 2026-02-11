package defpackage;

import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class awlm extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ awmk d;
    final /* synthetic */ awmm e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public awlm(awmk awmkVar, awmm awmmVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = awmkVar;
        this.e = awmmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((awlm) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00aa, code lost:
    
        if (r9 != r0) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c4 A[PHI: r1 r9
      0x00c4: PHI (r1v15 java.lang.Object) = (r1v13 java.lang.Object), (r1v20 java.lang.Object) binds: [B:29:0x00c2, B:9:0x001b] A[DONT_GENERATE, DONT_INLINE]
      0x00c4: PHI (r9v17 java.lang.Object) = (r9v14 java.lang.Object), (r9v0 java.lang.Object) binds: [B:29:0x00c2, B:9:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00fe  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        awmp awmpVar;
        Map map;
        Object objC;
        Object obj3 = fcyl.a;
        int i = this.c;
        if (i == 0) {
            fctl.b(obj);
            awmk awmkVar = this.d;
            Object obj4 = this.e.a.b;
            obj4.getClass();
            this.c = 1;
            obj = awmkVar.m((String) obj4, this);
            if (obj != obj3) {
            }
            return obj3;
        }
        if (i == 1) {
            fctl.b(obj);
        } else {
            if (i != 2) {
                if (i == 3) {
                    obj2 = this.a;
                    fctl.b(obj);
                    map = (Map) obj;
                    awmk awmkVar2 = this.d;
                    awmm awmmVar = this.e;
                    this.a = obj2;
                    this.c = 4;
                    obj = awmkVar2.j.a((awpx) obj2, awmmVar, map, this);
                    if (obj != obj3) {
                        awmk awmkVar3 = this.d;
                        awmp awmpVar2 = (awmp) obj;
                        final awmv awmvVar = awmpVar2.d;
                        final List listAo = fcva.ao(awmpVar2.c.b);
                        this.a = obj2;
                        this.b = awmpVar2;
                        this.c = 5;
                        final awjl awjlVarA = awjg.a((awpx) obj2);
                        eiju eijuVarB = ((awsk) awmkVar3.g).a.b("GroupsTableOperations#insertGroup", new Runnable() { // from class: awsg
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.lang.Runnable
                            public final void run() {
                                awqi awqiVarC = awsk.c(awmvVar);
                                awjl awjlVar = awjlVarA;
                                awqiVarC.m(awjlVar);
                                awqe awqeVarB = awqiVarC.b(new Supplier() { // from class: awqh
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Supplier
                                    public final Object get() {
                                        return new awqf();
                                    }
                                });
                                final dqsy dqsyVarB = awse.b();
                                dqru.b(awse.b(), "groups", awqeVarB, new Function() { // from class: awqb
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj5) {
                                        return Long.valueOf(dqsyVarB.P("groups", (dqst) obj5));
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                }, new Consumer() { // from class: awqc
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Consumer
                                    /* renamed from: accept */
                                    public final void z(Object obj5) {
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                        return Consumer$CC.$default$andThen(this, consumer);
                                    }
                                });
                                List<awnk> list = listAo;
                                ArrayList arrayList = new ArrayList(fcva.p(list, 10));
                                for (awnk awnkVar : list) {
                                    String[] strArr = awoq.a;
                                    awnu awnuVar = new awnu();
                                    awnuVar.c(awjlVar);
                                    awnuVar.b(awnkVar.a);
                                    arrayList.add(awnuVar.a());
                                }
                                awnr[] awnrVarArr = (awnr[]) arrayList.toArray(new awnr[0]);
                                awoq.b(3, (awnr[]) Arrays.copyOf(awnrVarArr, awnrVarArr.length));
                            }
                        });
                        eijuVarB.getClass();
                        objC = fdxs.c(eijuVarB, this);
                        if (objC != obj3) {
                        }
                        if (objC != obj3) {
                        }
                    }
                    return obj3;
                }
                if (i != 4) {
                    obj3 = this.b;
                    obj2 = this.a;
                    fctl.b(obj);
                    awmk awmkVar4 = this.d;
                    awmkVar4.c.d(obj2, obj3);
                    final awmp awmpVar3 = (awmp) obj3;
                    awmkVar4.k.d(new Consumer() { // from class: awll
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Consumer
                        /* renamed from: accept */
                        public final void z(Object obj5) {
                            ((akgn) obj5).a(fcva.b(awmpVar3));
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    });
                    return obj3;
                }
                obj2 = this.a;
                fctl.b(obj);
                awmk awmkVar32 = this.d;
                awmp awmpVar22 = (awmp) obj;
                final awmv awmvVar2 = awmpVar22.d;
                final List listAo2 = fcva.ao(awmpVar22.c.b);
                this.a = obj2;
                this.b = awmpVar22;
                this.c = 5;
                final awjl awjlVarA2 = awjg.a((awpx) obj2);
                eiju eijuVarB2 = ((awsk) awmkVar32.g).a.b("GroupsTableOperations#insertGroup", new Runnable() { // from class: awsg
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        awqi awqiVarC = awsk.c(awmvVar2);
                        awjl awjlVar = awjlVarA2;
                        awqiVarC.m(awjlVar);
                        awqe awqeVarB = awqiVarC.b(new Supplier() { // from class: awqh
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Supplier
                            public final Object get() {
                                return new awqf();
                            }
                        });
                        final dqsy dqsyVarB = awse.b();
                        dqru.b(awse.b(), "groups", awqeVarB, new Function() { // from class: awqb
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj5) {
                                return Long.valueOf(dqsyVarB.P("groups", (dqst) obj5));
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        }, new Consumer() { // from class: awqc
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Consumer
                            /* renamed from: accept */
                            public final void z(Object obj5) {
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                return Consumer$CC.$default$andThen(this, consumer);
                            }
                        });
                        List<awnk> list = listAo2;
                        ArrayList arrayList = new ArrayList(fcva.p(list, 10));
                        for (awnk awnkVar : list) {
                            String[] strArr = awoq.a;
                            awnu awnuVar = new awnu();
                            awnuVar.c(awjlVar);
                            awnuVar.b(awnkVar.a);
                            arrayList.add(awnuVar.a());
                        }
                        awnr[] awnrVarArr = (awnr[]) arrayList.toArray(new awnr[0]);
                        awoq.b(3, (awnr[]) Arrays.copyOf(awnrVarArr, awnrVarArr.length));
                    }
                });
                eijuVarB2.getClass();
                objC = fdxs.c(eijuVarB2, this);
                if (objC != obj3) {
                    objC = fctx.a;
                }
                if (objC != obj3) {
                    obj3 = awmpVar22;
                    awmk awmkVar42 = this.d;
                    awmkVar42.c.d(obj2, obj3);
                    final awmp awmpVar32 = (awmp) obj3;
                    awmkVar42.k.d(new Consumer() { // from class: awll
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Consumer
                        /* renamed from: accept */
                        public final void z(Object obj5) {
                            ((akgn) obj5).a(fcva.b(awmpVar32));
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    });
                }
                return obj3;
            }
            obj2 = this.a;
            fctl.b(obj);
            awmpVar = (awmp) fcva.X((List) obj);
            if (awmpVar.b()) {
                ekrw ekrwVarJ = awmk.a.j();
                ekrwVarJ.X(eksq.a, "BugleCME");
                ekrd ekrdVar = (ekrd) ekrwVarJ;
                ekrdVar.X(cqnc.ah, awmpVar.a);
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/core/group/CachingGroupManager$createRcsGroup$2$1", "invokeSuspend", 290, "CachingGroupManager.kt")).q("Trying to create a group that already exists.");
                return awmpVar;
            }
            awmk awmkVar5 = this.d;
            if (!awmkVar5.l.a()) {
                map = fcvp.a;
                awmk awmkVar22 = this.d;
                awmm awmmVar2 = this.e;
                this.a = obj2;
                this.c = 4;
                obj = awmkVar22.j.a((awpx) obj2, awmmVar2, map, this);
                if (obj != obj3) {
                }
                return obj3;
            }
            this.a = obj2;
            this.c = 3;
            obj = awmkVar5.f(this);
        }
        awmk awmkVar6 = this.d;
        awpx awpxVar = (awpx) obj;
        List listB = fcva.b(awpxVar);
        this.a = awpxVar;
        this.c = 2;
        Object objP = awmkVar6.p(listB, this);
        if (objP != obj3) {
            obj2 = awpxVar;
            obj = objP;
            awmpVar = (awmp) fcva.X((List) obj);
            if (awmpVar.b()) {
            }
        }
        return obj3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new awlm(this.d, this.e, fcxyVar);
    }
}

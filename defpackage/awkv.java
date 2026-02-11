package defpackage;

import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.Set;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class awkv implements awjc {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/core/destination/DestinationsTableOperations");
    private final fcyh b;
    private final byeq c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public awkv(byeq byeqVar, fcyh fcyhVar) {
        byeqVar.getClass();
        fcyhVar.getClass();
        this.c = byeqVar;
        this.b = fcyhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.awjc
    public final Object a(Set set, fcxy fcxyVar) {
        return fdin.a(eicg.a(this.b), new awks(null, set), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.awjc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(final String str, final awja awjaVar, fcxy fcxyVar) throws Throwable {
        awku awkuVar;
        if (fcxyVar instanceof awku) {
            awkuVar = (awku) fcxyVar;
            int i = awkuVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                awkuVar.c = i - Integer.MIN_VALUE;
            } else {
                awkuVar = new awku(this, fcxyVar);
            }
        }
        Object objC = awkuVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = awkuVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarA = this.c.a("DestinationsTableOperations#matchExactOrCreate", new ejxr() { // from class: awkp
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejxr
                public final Object get() {
                    String[] strArr = awko.a;
                    awkl awklVar = new awkl(awko.a);
                    awklVar.A("DestinationsTableOperations#matchExactQuery");
                    final awja awjaVar2 = awjaVar;
                    final String str2 = str;
                    awklVar.c(new Function() { // from class: awkq
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            awkn awknVar = (awkn) obj;
                            awknVar.ap(new dqpj("destinations.address", 1, String.valueOf(str2)));
                            awja awjaVar3 = awjaVar2;
                            awknVar.ap(new dqty("destinations.address_type", 1, Integer.valueOf(awjaVar3 == null ? 0 : awjaVar3.ordinal())));
                            return awknVar;
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    });
                    ekgb<awjq> ekgbVarZ = awklVar.b().z();
                    ekgbVarZ.getClass();
                    ArrayList arrayList = new ArrayList(fcva.p(ekgbVarZ, 10));
                    for (awjq awjqVar : ekgbVarZ) {
                        awjqVar.getClass();
                        arrayList.add(awkr.a(awjqVar));
                    }
                    awjb awjbVar = (awjb) fcva.Y(arrayList);
                    if (awjbVar != null) {
                        return awjbVar;
                    }
                    UUID uuidRandomUUID = UUID.randomUUID();
                    uuidRandomUUID.getClass();
                    awjl awjlVar = new awjl(uuidRandomUUID);
                    awjb awjbVar2 = new awjb(awjlVar, awjaVar2, str2);
                    ekrw ekrwVarH = awkv.a.h();
                    ekrwVarH.X(eksq.a, "BugleCME");
                    ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/core/destination/DestinationsTableOperations", "matchExactOrCreate$lambda$5", 54, "DestinationsTableOperations.kt")).t("Creating a new Destination with token %s", awjlVar);
                    awjt awjtVar = new awjt();
                    awjtVar.d(awjbVar2.a);
                    awjtVar.b(awjbVar2.c);
                    awjtVar.c(awjbVar2.b);
                    awjq awjqVarA = awjtVar.a();
                    final dqsy dqsyVarA = awko.a();
                    dqru.b(awko.a(), "destinations", awjqVarA, new Function() { // from class: awjn
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            return Long.valueOf(dqsyVarA.P("destinations", (dqst) obj));
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    }, new Consumer() { // from class: awjo
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    });
                    return awjbVar2;
                }
            });
            eijuVarA.getClass();
            awkuVar.c = 1;
            objC = fdxs.c(eijuVarA, awkuVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        objC.getClass();
        return objC;
    }
}

package defpackage;

import j$.time.Duration;
import j$.time.Instant;
import j$.util.concurrent.atomic.DesugarAtomicReference;
import j$.util.function.Function$CC;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import java.util.function.UnaryOperator;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class awgs {
    public final cogw a;
    public final Duration b;
    public Instant c;
    private final feav d = new feaz();
    private final AtomicReference e = new AtomicReference();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public awgs(cogw cogwVar, Duration duration) {
        this.a = cogwVar;
        this.b = duration;
        Instant instant = Instant.EPOCH;
        instant.getClass();
        this.c = instant;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object a() {
        return DesugarAtomicReference.updateAndGet(this.e, new UnaryOperator() { // from class: awgq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                awgs awgsVar = this.a;
                if (Duration.between(awgsVar.c, awgsVar.a.f()).compareTo(awgsVar.b) > 0) {
                    return null;
                }
                return obj;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:33:0x0020 */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0069, code lost:
    
        if (r7 != r1) goto L27;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v0, types: [fdap, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v1, types: [feav] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fdap fdapVar, fcxy fcxyVar) throws Throwable {
        awgr awgrVar;
        fdap fdapVar2;
        feav feavVar;
        feav feavVar2;
        if (fcxyVar instanceof awgr) {
            awgrVar = (awgr) fcxyVar;
            int i = awgrVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                awgrVar.d = i - Integer.MIN_VALUE;
            } else {
                awgrVar = new awgr(this, fcxyVar);
            }
        }
        final Object objA = awgrVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = awgrVar.d;
        try {
            if (i2 == 0) {
                fctl.b(objA);
                feav feavVar3 = this.d;
                awgrVar.a = fdapVar;
                awgrVar.e = (feaz) feavVar3;
                awgrVar.d = 1;
                if (feavVar3.b(awgrVar) != fcylVar) {
                    fdapVar2 = fdapVar;
                    feavVar = feavVar3;
                }
                return fcylVar;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                feav feavVar4 = (feav) awgrVar.a;
                fctl.b(objA);
                fdapVar = feavVar4;
                DesugarAtomicReference.updateAndGet(this.e, new UnaryOperator() { // from class: awgp
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        awgs awgsVar = this;
                        Instant instantF = awgsVar.a.f();
                        instantF.getClass();
                        awgsVar.c = instantF;
                        return objA;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                feavVar2 = fdapVar;
                return objA;
            }
            feaz feazVar = awgrVar.e;
            fdapVar2 = (fdap) awgrVar.a;
            fctl.b(objA);
            feavVar = feazVar;
            objA = a();
            feavVar2 = feavVar;
            if (objA == null) {
                awgrVar.a = feavVar;
                awgrVar.e = null;
                awgrVar.d = 2;
                objA = fdapVar2.invoke(awgrVar);
                fdapVar = feavVar;
            }
            return objA;
        } finally {
            fdapVar.d();
        }
    }
}

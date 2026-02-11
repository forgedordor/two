package defpackage;

import android.util.LruCache;
import j$.util.function.Function$CC;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class aukj extends LruCache {
    private final fcsu a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aukj(fcsu fcsuVar) {
        super(5);
        fcsuVar.getClass();
        this.a = fcsuVar;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.util.LruCache
    public final /* synthetic */ Object create(Object obj) {
        byte[] bArr;
        final int iIntValue = ((Number) obj).intValue();
        eieu eieuVarK = eiiy.k("CmsDatabaseOperations#getCmsKeyForIndex");
        try {
            bnbw bnbwVarA = bncb.a();
            bnbwVarA.A("getCmsKeyForIndex");
            bnbwVarA.e(new Function() { // from class: cpqg
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    bnca bncaVar = (bnca) obj2;
                    bncaVar.c(iIntValue);
                    bncaVar.e(1);
                    return bncaVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            bnbh bnbhVar = (bnbh) bnbwVarA.b().p();
            try {
                if (bnbhVar.moveToNext()) {
                    byte[] bArrF = bnbhVar.f();
                    bnbhVar.close();
                    eieuVarK.close();
                    bArr = bArrF;
                } else {
                    cqbd cqbdVarE = cpqk.a.e();
                    cqbdVarE.y("keyIndex", iIntValue);
                    cqbdVarE.y("keyType", 1);
                    cqbdVarE.I("No key found.");
                    cqbdVarE.r();
                    bnbhVar.close();
                    eieuVarK.close();
                    bArr = null;
                }
                if (bArr != null) {
                    return bArr;
                }
                throw new auki(a.g(iIntValue, "Failed to get encryption key at keyIndex "));
            } finally {
            }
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

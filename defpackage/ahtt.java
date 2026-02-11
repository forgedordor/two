package defpackage;

import j$.util.DesugarCollections;
import java.util.Map;
import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class ahtt {
    public final fcsu a;
    private final awgx b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ahtt(awgx awgxVar, fcsu fcsuVar) {
        awgxVar.getClass();
        fcsuVar.getClass();
        this.b = awgxVar;
        this.a = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(UUID uuid, fcxy fcxyVar) throws Throwable {
        ahtr ahtrVar;
        if (fcxyVar instanceof ahtr) {
            ahtrVar = (ahtr) fcxyVar;
            int i = ahtrVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ahtrVar.c = i - Integer.MIN_VALUE;
            } else {
                ahtrVar = new ahtr(this, fcxyVar);
            }
        }
        Object objB = ahtrVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ahtrVar.c;
        if (i2 == 0) {
            fctl.b(objB);
            awgx awgxVar = this.b;
            ahts ahtsVar = new ahts(this, uuid, null);
            ahtrVar.c = 1;
            objB = awgxVar.b(uuid, ahtsVar, ahtrVar);
            if (objB == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objB);
        }
        Map mapUnmodifiableMap = DesugarCollections.unmodifiableMap(((aiay) objB).b);
        int i3 = fdcj.a;
        String strC = new fdbi(arjl.class).c();
        strC.getClass();
        Boolean bool = (Boolean) mapUnmodifiableMap.get(strC);
        return Boolean.valueOf(bool != null ? bool.booleanValue() : false);
    }
}

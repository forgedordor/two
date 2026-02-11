package defpackage;

import java.util.Collection;

/* compiled from: PG */
/* loaded from: classes6.dex */
final /* synthetic */ class fdqb {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(fdpl fdplVar, Collection collection, fcxy fcxyVar) throws Throwable {
        fdpz fdpzVar;
        if (fcxyVar instanceof fdpz) {
            fdpzVar = (fdpz) fcxyVar;
            int i = fdpzVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                fdpzVar.c = i - Integer.MIN_VALUE;
            } else {
                fdpzVar = new fdpz(fcxyVar);
            }
        }
        Object obj = fdpzVar.b;
        Object obj2 = fcyl.a;
        int i2 = fdpzVar.c;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj3 = fdpzVar.a;
            fctl.b(obj);
            return obj3;
        }
        fctl.b(obj);
        fdpm fdqaVar = new fdqa(collection);
        fdpzVar.a = collection;
        fdpzVar.c = 1;
        return fdplVar.a(fdqaVar, fdpzVar) == obj2 ? obj2 : collection;
    }
}

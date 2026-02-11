package defpackage;

import java.util.ArrayList;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes.dex */
final class pgc implements fdpm {
    final /* synthetic */ fdci a;
    final /* synthetic */ fdpm b;
    final /* synthetic */ String[] c;
    final /* synthetic */ int[] d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public pgc(fdci fdciVar, fdpm fdpmVar, String[] strArr, int[] iArr) {
        this.a = fdciVar;
        this.b = fdpmVar;
        this.c = strArr;
        this.d = iArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: fO(Ljava/lang/Object;Lfcxy;)Ljava/lang/Object; */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004e, code lost:
    
        if (r13.fO(r2, r0) == r1) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0094, code lost:
    
        if (r13.fO(r2, r0) == r1) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0096, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(int[] iArr, fcxy fcxyVar) throws Throwable {
        pgb pgbVar;
        if (fcxyVar instanceof pgb) {
            pgbVar = (pgb) fcxyVar;
            int i = pgbVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                pgbVar.c = i - Integer.MIN_VALUE;
            } else {
                pgbVar = new pgb(this, fcxyVar);
            }
        }
        Object obj = pgbVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = pgbVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            fdci fdciVar = this.a;
            if (fdciVar.a == null) {
                fdpm fdpmVar = this.b;
                Set setO = fcur.O(this.c);
                pgbVar.d = iArr;
                pgbVar.c = 1;
            } else {
                String[] strArr = this.c;
                int[] iArr2 = this.d;
                ArrayList arrayList = new ArrayList();
                int i3 = 0;
                int i4 = 0;
                while (i3 < strArr.length) {
                    String str = strArr[i3];
                    int i5 = i4 + 1;
                    Object obj2 = fdciVar.a;
                    if (obj2 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    int i6 = iArr2[i4];
                    if (((int[]) obj2)[i6] != iArr[i6]) {
                        arrayList.add(str);
                    }
                    i3++;
                    i4 = i5;
                }
                if (!arrayList.isEmpty()) {
                    fdpm fdpmVar2 = this.b;
                    Set setAv = fcva.av(arrayList);
                    pgbVar.d = iArr;
                    pgbVar.c = 2;
                }
            }
        } else {
            if (i2 != 1 && i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            iArr = pgbVar.d;
            fctl.b(obj);
        }
        this.a.a = iArr;
        return fctx.a;
    }
}

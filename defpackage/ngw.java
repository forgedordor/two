package defpackage;

import java.util.ArrayList;

/* compiled from: PG */
/* loaded from: classes.dex */
final class ngw implements ngr {
    private final ArrayList a = new ArrayList();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int g(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                return arrayList.size();
            }
            if (j < ((nut) arrayList.get(i)).b) {
                return i;
            }
            i++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ngr
    public final long a(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return Long.MIN_VALUE;
        }
        if (j < ((nut) arrayList.get(0)).b) {
            return ((nut) arrayList.get(0)).b;
        }
        for (int i = 1; i < arrayList.size(); i++) {
            long j2 = ((nut) arrayList.get(i)).b;
            if (j < j2) {
                long j3 = ((nut) arrayList.get(i - 1)).d;
                return (j3 == -9223372036854775807L || j3 <= j || j3 >= j2) ? j2 : j3;
            }
        }
        long j4 = ((nut) ekis.j(arrayList)).d;
        if (j4 == -9223372036854775807L || j >= j4) {
            return Long.MIN_VALUE;
        }
        return j4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ngr
    public final long b(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty() || j < ((nut) arrayList.get(0)).b) {
            return -9223372036854775807L;
        }
        for (int i = 1; i < arrayList.size(); i++) {
            long j2 = ((nut) arrayList.get(i)).b;
            if (j == j2) {
                return j2;
            }
            if (j < j2) {
                nut nutVar = (nut) arrayList.get(i - 1);
                long j3 = nutVar.d;
                return (j3 == -9223372036854775807L || j3 > j) ? nutVar.b : j3;
            }
        }
        nut nutVar2 = (nut) ekis.j(arrayList);
        long j4 = nutVar2.d;
        return (j4 == -9223372036854775807L || j < j4) ? nutVar2.b : j4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ngr
    public final ekgb c(long j) {
        int iG = g(j);
        if (iG == 0) {
            int i = ekgb.d;
            return ekoe.a;
        }
        nut nutVar = (nut) this.a.get(iG - 1);
        long j2 = nutVar.d;
        if (j2 == -9223372036854775807L || j < j2) {
            return nutVar.a;
        }
        int i2 = ekgb.d;
        return ekoe.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ngr
    public final void d() {
        this.a.clear();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ngr
    public final void e(long j) {
        int iG = g(j);
        if (iG == 0) {
            return;
        }
        ArrayList arrayList = this.a;
        int i = iG - 1;
        long j2 = ((nut) arrayList.get(i)).d;
        if (j2 == -9223372036854775807L || j2 >= j) {
            iG = i;
        }
        arrayList.subList(0, iG).clear();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0023  */
    @Override // defpackage.ngr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f(nut nutVar, long j) {
        boolean z;
        long j2 = nutVar.b;
        mee.a(j2 != -9223372036854775807L);
        if (j2 <= j) {
            long j3 = nutVar.d;
            z = j3 == -9223372036854775807L || j < j3;
        }
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                arrayList.add(0, nutVar);
                return z;
            }
            if (j2 >= ((nut) arrayList.get(size)).b) {
                arrayList.add(size + 1, nutVar);
                return z;
            }
            z &= ((nut) arrayList.get(size)).b > j;
        }
    }
}

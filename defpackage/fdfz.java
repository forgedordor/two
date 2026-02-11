package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fdfz implements Iterator, fdcn {
    final /* synthetic */ fdga a;
    private int b = -1;
    private int c;
    private int d;
    private fddq e;
    private int f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdfz(fdga fdgaVar) {
        this.a = fdgaVar;
        int i = fddu.i(0, 0, fdgaVar.a.length());
        this.c = i;
        this.d = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        int i = this.d;
        if (i < 0) {
            this.b = 0;
            this.e = null;
            return;
        }
        fdga fdgaVar = this.a;
        int i2 = fdgaVar.b;
        if (i2 > 0) {
            int i3 = this.f + 1;
            this.f = i3;
            if (i3 < i2) {
                CharSequence charSequence = fdgaVar.a;
                if (i > charSequence.length()) {
                    this.e = new fddq(this.c, fdgn.u(fdgaVar.a));
                    this.d = -1;
                } else {
                    Object objA = fdgaVar.c.a(charSequence, Integer.valueOf(this.d));
                    if (objA == null) {
                        this.e = new fddq(this.c, fdgn.u(charSequence));
                        this.d = -1;
                    } else {
                        fcti fctiVar = (fcti) objA;
                        int iIntValue = ((Number) fctiVar.a).intValue();
                        int iIntValue2 = ((Number) fctiVar.b).intValue();
                        this.e = fddu.r(this.c, iIntValue);
                        int i4 = iIntValue + iIntValue2;
                        this.c = i4;
                        this.d = i4 + (iIntValue2 == 0 ? 1 : 0);
                    }
                }
            }
        }
        this.b = 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b == -1) {
            a();
        }
        return this.b == 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        if (this.b == -1) {
            a();
        }
        if (this.b == 0) {
            throw new NoSuchElementException();
        }
        fddq fddqVar = this.e;
        fddqVar.getClass();
        this.e = null;
        this.b = -1;
        return fddqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

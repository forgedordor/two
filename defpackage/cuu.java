package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class cuu extends cvh {
    public cus a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cuu() {
        this((byte[]) null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object a(int i) {
        if (i < 0 || i >= this.c) {
            m(i);
        }
        Object[] objArr = this.b;
        Object obj = objArr[i];
        if (i != this.c - 1) {
            fcur.n(objArr, objArr, i, i + 1, this.c);
        }
        int i2 = this.c - 1;
        this.c = i2;
        objArr[i2] = null;
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object b(int i, Object obj) {
        if (i < 0 || i >= this.c) {
            m(i);
        }
        Object[] objArr = this.b;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c() {
        fcur.d(this.b, null, 0, this.c);
        this.c = 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(int i, int i2) {
        int i3;
        if (i < 0 || i > (i3 = this.c) || i2 < 0 || i2 > i3) {
            cwh.c("Start (" + i + ") and end (" + i2 + ") must be in 0.." + this.c);
        }
        if (i2 < i) {
            cwh.a("Start (" + i + ") is more than end (" + i2 + ')');
        }
        if (i2 != i) {
            int i4 = this.c;
            if (i2 < i4) {
                Object[] objArr = this.b;
                fcur.n(objArr, objArr, i, i2, i4);
            }
            int i5 = this.c;
            int i6 = i5 - (i2 - i);
            fcur.d(this.b, null, i6, i5);
            this.c = i6;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(int i, Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        Object[] objArr2 = new Object[Math.max(i, (length * 3) / 2)];
        fcur.n(objArr, objArr2, 0, 0, length);
        this.b = objArr2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(int i) {
        cwh.c("Index " + i + " must be in 0.." + this.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean g(Object obj) {
        int iJ = j(obj);
        if (iJ < 0) {
            return false;
        }
        a(iJ);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h(Object obj) {
        int i = this.c + 1;
        Object[] objArr = this.b;
        if (objArr.length < i) {
            e(i, objArr);
        }
        Object[] objArr2 = this.b;
        int i2 = this.c;
        objArr2[i2] = obj;
        this.c = i2 + 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i(List list) {
        int i = this.c;
        if (list.isEmpty()) {
            return;
        }
        int size = list.size() + i;
        Object[] objArr = this.b;
        if (objArr.length < size) {
            e(size, objArr);
        }
        Object[] objArr2 = this.b;
        int size2 = list.size();
        for (int i2 = 0; i2 < size2; i2++) {
            objArr2[i2 + i] = list.get(i2);
        }
        this.c += list.size();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public cuu(int i) {
        super(i);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0002: CONSTRUCTOR (16 int) A[MD:(int):void (m)] (LINE:3) call: cvh.<init>(int):void type: SUPER */
    public /* synthetic */ cuu(byte[] bArr) {
        super(16);
    }
}

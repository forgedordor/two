package defpackage;

import java.io.IOException;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ekyd extends ekye {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ekyd(ekxe ekxeVar, ekxk ekxkVar) {
        super(ekxeVar, ekxkVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ekyd c(ekxa ekxaVar) throws IOException {
        byte bA = ekxaVar.a();
        if (bA != 1) {
            throw new IOException(a.g(bA, "Unsupported S2LatLngRect encoding version "));
        }
        ekxe ekxeVar = new ekxe(ekxaVar.b(), ekxaVar.b());
        ekxk ekxkVar = new ekxk(ekxaVar.b(), ekxaVar.b());
        if (k(ekxeVar, ekxkVar)) {
            return new ekyd(ekxeVar, ekxkVar);
        }
        throw new IOException("Decoded lat and lng intervals do not form a valid S2LatLngRect.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ekyd d() {
        return new ekyd(new ekxe(1.0d, 0.0d), ekxk.c());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ekyd f() {
        return new ekyd(new ekxe(-1.5707963267948966d, 1.5707963267948966d), ekxk.d());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ekye
    public final ekxe a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ekye
    public final ekxk b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:15:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ekyd e(ekyb ekybVar) {
        ekxe ekxeVarB = this.a.b(ekybVar.a().c);
        ekxe ekxeVar = new ekxe(-1.5707963267948966d, 1.5707963267948966d);
        ekxe ekxeVar2 = new ekxe(Math.max(ekxeVarB.a, ekxeVar.a), Math.min(ekxeVarB.b, ekxeVar.b));
        double d = ekybVar.b().c;
        ekxk ekxkVar = new ekxk(this.b);
        if (d >= 0.0d) {
            if (!ekxkVar.l()) {
                if (ekxkVar.a() + d + d + 4.440892098500626E-16d >= 6.283185307179586d) {
                    ekxkVar.h();
                } else {
                    ekxkVar.f(ekxc.b(ekxkVar.a - d), ekxc.b(ekxkVar.b + d), false);
                    if (ekxkVar.a <= -3.141592653589793d) {
                        ekxkVar.a = 3.141592653589793d;
                    }
                }
            }
        } else if (!ekxkVar.m()) {
            if ((ekxkVar.a() + (d + d)) - 4.440892098500626E-16d <= 0.0d) {
                ekxkVar.g();
            }
        }
        return new ekyd(ekxeVar2, ekxkVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ekyd g() {
        ekxe ekxeVar = this.a;
        return (ekxeVar.a == -1.5707963267948966d || ekxeVar.b == 1.5707963267948966d) ? new ekyd(ekxeVar, ekxk.d()) : this;
    }
}

package defpackage;

import com.google.communication.synapse.security.scytale.NativeMessageEncryptorV2;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class bwav extends bwkk {
    public final eyfx a;
    public final basd b;
    public final String c;
    public final ekib d;
    public final boolean e;
    public final boolean f;
    public final elss g;
    public final NativeMessageEncryptorV2 h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bwav(eyfx eyfxVar, basd basdVar, String str, ekib ekibVar, boolean z, boolean z2, elss elssVar, NativeMessageEncryptorV2 nativeMessageEncryptorV2) {
        this.a = eyfxVar;
        this.b = basdVar;
        this.c = str;
        this.d = ekibVar;
        this.e = z;
        this.f = z2;
        this.g = elssVar;
        this.h = nativeMessageEncryptorV2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bwkk
    public final basd a() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bwkk
    public final ekib b() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bwkk
    public final elss c() {
        return this.g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bwkk
    public final NativeMessageEncryptorV2 d() {
        return this.h;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bwkk
    public final eyfx e() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bwkk) {
            bwkk bwkkVar = (bwkk) obj;
            if (this.a.equals(bwkkVar.e()) && this.b.equals(bwkkVar.a()) && this.c.equals(bwkkVar.f()) && this.d.equals(bwkkVar.b()) && this.e == bwkkVar.h() && this.f == bwkkVar.g() && this.g.equals(bwkkVar.c()) && this.h.equals(bwkkVar.d())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bwkk
    public final String f() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bwkk
    public final boolean g() {
        return this.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bwkk
    public final boolean h() {
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((((((((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ (true != this.e ? 1237 : 1231)) * 1000003) ^ (true == this.f ? 1231 : 1237)) * 1000003) ^ this.g.hashCode()) * 1000003) ^ this.h.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        NativeMessageEncryptorV2 nativeMessageEncryptorV2 = this.h;
        elss elssVar = this.g;
        ekib ekibVar = this.d;
        basd basdVar = this.b;
        return "MessageEncryptParams{secretMessage=" + this.a.toString() + ", rcsMessageId=" + basdVar.toString() + ", localRegistrationId=" + this.c + ", normalizedDestinationWithRegistrations=" + ekibVar.toString() + ", isReceipt=" + this.e + ", forceOtk=" + this.f + ", messageType=" + elssVar.toString() + ", messageEncryptor=" + nativeMessageEncryptorV2.toString() + "}";
    }
}

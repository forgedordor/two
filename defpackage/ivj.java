package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ivj extends iyw {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ivj() {
        super(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.iyw
    public final float a(float f, ivy ivyVar, ivy ivyVar2) {
        return Float.intBitsToFloat((int) (ivyVar2.h(ivyVar, (Float.floatToRawIntBits(((int) (ivyVar.g() >> 32)) / 2.0f) << 32) | (Float.floatToRawIntBits(f) & 4294967295L)) & 4294967295L));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ivj(fdat fdatVar) {
        super(fdatVar);
    }
}

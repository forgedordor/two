package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class dtc implements dwy {
    final /* synthetic */ dtd a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dtc(dtd dtdVar) {
        this.a = dtdVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwy
    public final float a(float f) {
        if (Float.isNaN(f)) {
            return 0.0f;
        }
        dtd dtdVar = this.a;
        float fFloatValue = ((Number) dtdVar.a.invoke(Float.valueOf(f))).floatValue();
        dtdVar.e.b(Boolean.valueOf(fFloatValue > 0.0f));
        dtdVar.f.b(Boolean.valueOf(fFloatValue < 0.0f));
        return fFloatValue;
    }
}

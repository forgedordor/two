package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public abstract class fxg extends icr implements jbd, jbp, jcb {
    public final boolean a;
    public final fdae b;
    public fxl c;
    public float d;
    public boolean f;
    public final ebk h;
    private final float i;
    private final ijh j;
    public long e = 0;
    public final cuu g = new cuu((byte[]) null);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fxg(ebk ebkVar, boolean z, float f, ijh ijhVar, fdae fdaeVar) {
        this.h = ebkVar;
        this.a = z;
        this.i = f;
        this.j = ijhVar;
        this.b = fdaeVar;
    }

    public abstract void a(ebm ebmVar, long j, float f);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.icr
    public final boolean dN() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.icr
    public final void dU() {
        fdil.d(E(), null, null, new fxf(this, null), 3);
    }

    public abstract void e(imz imzVar);

    public abstract void g();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jcb
    public final void i(long j) {
        float fEn;
        this.f = true;
        kio kioVarG = jbg.g(this);
        this.e = kjh.d(j);
        float f = this.i;
        if (Float.isNaN(f)) {
            boolean z = this.a;
            long j2 = this.e;
            fEn = ihs.a(iht.a(ihz.c(j2), ihz.a(j2))) / 2.0f;
            if (z) {
                fEn += kioVarG.en(10.0f);
            }
        } else {
            fEn = kioVarG.en(f);
        }
        this.d = fEn;
        cuu cuuVar = this.g;
        Object[] objArr = cuuVar.b;
        int i = cuuVar.c;
        for (int i2 = 0; i2 < i; i2++) {
            k((ebo) objArr[i2]);
        }
        cuuVar.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long j() {
        return this.j.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void k(ebo eboVar) {
        if (eboVar instanceof ebm) {
            a((ebm) eboVar, this.e, this.d);
            return;
        }
        if (eboVar instanceof ebn) {
            ebm ebmVar = ((ebn) eboVar).a;
            g();
        } else if (eboVar instanceof ebl) {
            ebm ebmVar2 = ((ebl) eboVar).a;
            g();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:15:0x007a  */
    @Override // defpackage.jbp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(imw imwVar) {
        imw imwVar2;
        imwVar.p();
        fxl fxlVar = this.c;
        if (fxlVar != null) {
            float f = this.d;
            long j = j();
            float fFloatValue = ((Number) fxlVar.c.d()).floatValue();
            if (fFloatValue > 0.0f) {
                long jF = ijg.f(ije.d(j), ije.c(j), ije.b(j), fFloatValue, ije.f(j));
                if (fxlVar.a) {
                    float fC = ihz.c(imwVar.b());
                    float fA = ihz.a(imwVar.b());
                    imt imtVarT = imwVar.t();
                    long jA = imtVarT.a();
                    imtVarT.b().l();
                    try {
                        imtVarT.c.b(0.0f, 0.0f, fC, fA, 1);
                        imwVar2 = imwVar;
                        imy.e(imwVar2, jF, f, 0L, null, 0, 124);
                    } finally {
                        imtVarT.b().j();
                        imtVarT.h(jA);
                    }
                } else {
                    imwVar2 = imwVar;
                    imy.e(imwVar2, jF, f, 0L, null, 0, 124);
                }
            } else {
                imwVar2 = imwVar;
            }
        }
        e(imwVar2);
    }

    @Override // defpackage.jbp
    public final /* synthetic */ void t() {
    }

    @Override // defpackage.jcb
    public final /* synthetic */ void ea(ivy ivyVar) {
    }
}

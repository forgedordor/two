package defpackage;

import java.util.Objects;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class bfe {
    public bco b;
    bco c;
    bco d;
    public bfy e;
    public bfd f;
    bgb a = null;
    public bfo g = null;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static bkw b(bbn bbnVar, int i, int i2, int i3) {
        return bbnVar != null ? bbnVar.a() : bbo.a(i, i2, i3, 4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int a() {
        int iC;
        box.b();
        lcg.d(this.b != null, "The ImageReader is not initialized.");
        bco bcoVar = this.b;
        synchronized (bcoVar.a) {
            iC = bcoVar.d.c() - bcoVar.b;
        }
        return iC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void c(bgb bgbVar) {
        box.b();
        lcg.d(bgbVar.i.size() == 1, "only one capture stage is supported.");
        lcg.d(a() > 0, "Too many acquire images. Close image to be able to process next.");
        this.a = bgbVar;
        bqk.i(bgbVar.j, new bfb(this, bgbVar), bpc.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void d(bgi bgiVar) {
        box.b();
        bgb bgbVar = this.a;
        if (bgbVar != null) {
            if (bgbVar.a == bgiVar.a()) {
                bgb bgbVar2 = this.a;
                bbg bbgVarB = bgiVar.b();
                box.b();
                bge bgeVar = bgbVar2.l;
                if (bgeVar.f) {
                    return;
                }
                bgv bgvVar = bgeVar.a;
                box.b();
                boolean z = false;
                if (bgvVar.a > 0) {
                    bgvVar.a = 0;
                    z = true;
                }
                if (!z) {
                    bgeVar.f(bbgVarB);
                }
                bgeVar.d();
                bgeVar.d.c(bbgVarB);
                if (z) {
                    bgeVar.b.c(bgvVar);
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(bkw bkwVar) {
        bkwVar.j(new bkv() { // from class: bev
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Removed duplicated region for block: B:23:0x007c A[Catch: IllegalStateException -> 0x00d4, TryCatch #0 {IllegalStateException -> 0x00d4, blocks: (B:3:0x0004, B:5:0x000b, B:8:0x0014, B:10:0x0028, B:12:0x003c, B:14:0x0058, B:16:0x0063, B:18:0x0067, B:19:0x0070, B:21:0x0074, B:24:0x007e, B:28:0x0087, B:30:0x0092, B:31:0x00a0, B:34:0x00aa, B:36:0x00ae, B:37:0x00b1, B:23:0x007c, B:39:0x00b7, B:41:0x00c0, B:43:0x00c4), top: B:50:0x0004 }] */
            @Override // defpackage.bkv
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void a(bkw bkwVar2) {
                bfe bfeVar = this.a;
                try {
                    bbm bbmVarF = bkwVar2.f();
                    if (bbmVarF == null) {
                        bgb bgbVar = bfeVar.a;
                        if (bgbVar != null) {
                            bfeVar.d(new bel(bgbVar.a, new bbg("Failed to acquire latest image", null)));
                            return;
                        }
                        return;
                    }
                    box.b();
                    if (bfeVar.a == null) {
                        Objects.toString(bbmVarF);
                        bbs.f("CaptureNode", "Discarding ImageProxy which was inadvertently acquired: ".concat(bbmVarF.toString()));
                        bbmVarF.close();
                        return;
                    }
                    if (((Integer) bbmVarF.e().c().c(bfeVar.a.h)) == null) {
                        bbs.f("CaptureNode", "Discarding ImageProxy which was acquired for aborted request");
                        bbmVarF.close();
                        return;
                    }
                    box.b();
                    bfy bfyVar = bfeVar.e;
                    bfyVar.getClass();
                    ((bej) bfyVar).a.accept(new bek(bfeVar.a, bbmVarF));
                    bgb bgbVar2 = bfeVar.a;
                    bfd bfdVar = bfeVar.f;
                    if (bfdVar == null || ((bee) bfdVar).c.size() <= 1) {
                        bfeVar.a = null;
                    } else {
                        bgb bgbVar3 = bfeVar.a;
                        if (bgbVar3 != null) {
                            bgbVar3.b.o(bbmVarF.a());
                        }
                        bgb bgbVar4 = bfeVar.a;
                        if (bgbVar4 != null && bgbVar4.b.n()) {
                        }
                    }
                    int i = bgbVar2.k;
                    if (i != -1 && i != 100) {
                        bgbVar2.k = 100;
                        bge bgeVar = bgbVar2.l;
                        box.b();
                        if (!bgeVar.f) {
                            bgeVar.a.i().execute(new Runnable() { // from class: bgs
                                @Override // java.lang.Runnable
                                public final void run() {
                                }
                            });
                        }
                    }
                    bge bgeVar2 = bgbVar2.l;
                    box.b();
                    if (bgeVar2.f) {
                        return;
                    }
                    if (!bgeVar2.g) {
                        bgeVar2.e();
                    }
                    bgeVar2.d.b(null);
                } catch (IllegalStateException e) {
                    bgb bgbVar5 = bfeVar.a;
                    if (bgbVar5 != null) {
                        bfeVar.d(new bel(bgbVar5.a, new bbg("Failed to acquire latest image", e)));
                    }
                }
            }
        }, bpn.a());
    }
}

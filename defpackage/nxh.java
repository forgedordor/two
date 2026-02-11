package defpackage;

import android.graphics.Bitmap;
import android.graphics.Rect;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class nxh implements nvn {
    private final mfr a = new mfr();
    private final mfr b = new mfr();
    private final nxg c;
    private Inflater d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public nxh(List list) throws NumberFormatException {
        int i;
        nxg nxgVar = new nxg();
        this.c = nxgVar;
        for (String str : mgb.ah(new String((byte[]) list.get(0), StandardCharsets.UTF_8).trim(), "\\r?\\n")) {
            if (str.startsWith("palette: ")) {
                String[] strArrAh = mgb.ah(str.substring(9), ",");
                nxgVar.d = new int[strArrAh.length];
                for (int i2 = 0; i2 < strArrAh.length; i2++) {
                    int[] iArr = nxgVar.d;
                    try {
                        i = Integer.parseInt(strArrAh[i2].trim(), 16);
                    } catch (RuntimeException unused) {
                        i = 0;
                    }
                    iArr[i2] = i;
                }
            } else if (str.startsWith("size: ")) {
                String[] strArrAh2 = mgb.ah(str.substring(6).trim(), "x");
                if (strArrAh2.length == 2) {
                    try {
                        nxgVar.e = Integer.parseInt(strArrAh2[0]);
                        nxgVar.f = Integer.parseInt(strArrAh2[1]);
                        nxgVar.b = true;
                    } catch (RuntimeException e) {
                        mff.g("VobsubParser", "Parsing IDX failed", e);
                    }
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nvn
    public final /* synthetic */ nva a(byte[] bArr, int i, int i2) {
        return nvj.a(this, bArr, i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01cd  */
    @Override // defpackage.nvn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(byte[] bArr, int i, int i2, nvm nvmVar, meo meoVar) {
        ekgb ekgbVarR;
        Rect rect;
        mfr mfrVar = this.a;
        mfrVar.I(bArr, i + i2);
        mfrVar.K(i);
        if (this.d == null) {
            this.d = new Inflater();
        }
        mfr mfrVar2 = this.b;
        if (mgb.ad(mfrVar, mfrVar2, this.d)) {
            mfrVar.I(mfrVar2.a, mfrVar2.c);
        }
        nxg nxgVar = this.c;
        nxgVar.c = false;
        mdu mduVarA = null;
        nxgVar.g = null;
        nxgVar.h = -1;
        nxgVar.i = -1;
        int iA = mfrVar.a();
        if (iA < 2) {
            mduVarA = null;
        } else if (mfrVar.n() == iA) {
            int[] iArr = nxgVar.d;
            if (iArr != null && nxgVar.b) {
                mfrVar.L(mfrVar.n() - 2);
                int iN = mfrVar.n();
                while (mfrVar.b < iN && mfrVar.a() > 0) {
                    switch (mfrVar.j()) {
                        case 3:
                            if (mfrVar.a() < 2) {
                                break;
                            } else {
                                int iJ = mfrVar.j();
                                int iJ2 = mfrVar.j();
                                int[] iArr2 = nxgVar.a;
                                iArr2[3] = nxg.a(iArr, iJ >> 4);
                                iArr2[2] = nxg.a(iArr, iJ & 15);
                                iArr2[1] = nxg.a(iArr, iJ2 >> 4);
                                iArr2[0] = nxg.a(iArr, iJ2 & 15);
                                nxgVar.c = true;
                            }
                        case 4:
                            if (mfrVar.a() < 2 || !nxgVar.c) {
                                break;
                            } else {
                                int iJ3 = mfrVar.j();
                                int iJ4 = mfrVar.j();
                                int[] iArr3 = nxgVar.a;
                                iArr3[3] = nxg.b(iArr3[3], iJ3 >> 4);
                                iArr3[2] = nxg.b(iArr3[2], iJ3 & 15);
                                iArr3[1] = nxg.b(iArr3[1], iJ4 >> 4);
                                iArr3[0] = nxg.b(iArr3[0], iJ4 & 15);
                            }
                            break;
                        case 5:
                            if (mfrVar.a() < 6) {
                                break;
                            } else {
                                int iJ5 = mfrVar.j();
                                int iJ6 = mfrVar.j();
                                int i3 = iJ6 >> 4;
                                int iJ7 = ((iJ6 & 15) << 8) | mfrVar.j();
                                int iJ8 = mfrVar.j();
                                int iJ9 = mfrVar.j();
                                nxgVar.g = new Rect((iJ5 << 4) | i3, (iJ8 << 4) | (iJ9 >> 4), iJ7 + 1, (((iJ9 & 15) << 8) | mfrVar.j()) + 1);
                            }
                        case 6:
                            if (mfrVar.a() < 4) {
                                break;
                            } else {
                                nxgVar.h = mfrVar.n();
                                nxgVar.i = mfrVar.n();
                            }
                    }
                }
            }
            if (nxgVar.d != null && nxgVar.b && nxgVar.c && (rect = nxgVar.g) != null && nxgVar.h != -1 && nxgVar.i != -1 && rect.width() >= 2 && nxgVar.g.height() >= 2) {
                Rect rect2 = nxgVar.g;
                int[] iArr4 = new int[rect2.width() * rect2.height()];
                mfq mfqVar = new mfq();
                mfrVar.K(nxgVar.h);
                mfqVar.i(mfrVar);
                nxgVar.c(mfqVar, true, rect2, iArr4);
                mfrVar.K(nxgVar.i);
                mfqVar.i(mfrVar);
                nxgVar.c(mfqVar, false, rect2, iArr4);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr4, rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888);
                mdt mdtVar = new mdt();
                mdtVar.b = bitmapCreateBitmap;
                mdtVar.f = rect2.left / nxgVar.e;
                mdtVar.g = 0;
                mdtVar.c(rect2.top / nxgVar.f, 0);
                mdtVar.e = 0;
                mdtVar.h = rect2.width() / nxgVar.e;
                mdtVar.i = rect2.height() / nxgVar.f;
                mduVarA = mdtVar.a();
            }
        }
        if (mduVarA != null) {
            ekgbVarR = ekgb.r(mduVarA);
        } else {
            int i4 = ekgb.d;
            ekgbVarR = ekoe.a;
        }
        meoVar.a(new nut(ekgbVarR, -9223372036854775807L, 5000000L));
    }

    @Override // defpackage.nvn
    public final /* synthetic */ void c() {
    }
}

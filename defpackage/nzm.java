package defpackage;

import android.util.SparseArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: PG */
/* loaded from: classes.dex */
final class nzm implements nze {
    final /* synthetic */ nzn a;
    private final mfq b = new mfq(new byte[5]);
    private final SparseArray c = new SparseArray();
    private final SparseIntArray d = new SparseIntArray();
    private final int e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public nzm(nzn nznVar, int i) {
        this.a = nznVar;
        this.e = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01a8  */
    /* JADX WARN: Type inference failed for: r5v15, types: [nzf] */
    /* JADX WARN: Type inference failed for: r5v22, types: [nzf] */
    @Override // defpackage.nze
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(mfr mfrVar) {
        nzp nzpVar;
        char c;
        int i;
        nyy nyyVar;
        nyy nyyVar2;
        int i2;
        mfq mfqVar;
        if (mfrVar.j() != 2) {
            return;
        }
        nzn nznVar = this.a;
        int i3 = 0;
        mfy mfyVar = (mfy) nznVar.a.get(0);
        if ((mfrVar.j() & 128) != 0) {
            mfrVar.L(1);
            int iN = mfrVar.n();
            int i4 = 3;
            mfrVar.L(3);
            mfq mfqVar2 = this.b;
            mfrVar.E(mfqVar2, 2);
            mfqVar2.n(3);
            int i5 = 13;
            nznVar.h = mfqVar2.d(13);
            mfrVar.E(mfqVar2, 2);
            int i6 = 4;
            mfqVar2.n(4);
            int i7 = 12;
            mfrVar.L(mfqVar2.d(12));
            SparseArray sparseArray = this.c;
            sparseArray.clear();
            SparseIntArray sparseIntArray = this.d;
            sparseIntArray.clear();
            int iA = mfrVar.a();
            while (iA > 0) {
                int i8 = 5;
                mfrVar.E(mfqVar2, 5);
                int iD = mfqVar2.d(8);
                mfqVar2.n(i4);
                int iD2 = mfqVar2.d(i5);
                mfqVar2.n(i6);
                int iD3 = mfqVar2.d(i7);
                int i9 = mfrVar.b;
                int i10 = i9 + iD3;
                int iJ = i3;
                String strTrim = null;
                ArrayList arrayList = null;
                int i11 = -1;
                while (mfrVar.b < i10) {
                    int iJ2 = mfrVar.j();
                    int iJ3 = mfrVar.b + mfrVar.j();
                    if (iJ3 > i10) {
                        mfq mfqVar3 = mfqVar2;
                        mfrVar.K(i10);
                        nzpVar = new nzp(i11, strTrim, iJ, arrayList, Arrays.copyOfRange(mfrVar.a, i9, i10));
                        if (iD != 6 || iD == 5) {
                            iD = nzpVar.a;
                        }
                        iA -= iD3 + 5;
                        if (nznVar.c.get(iD2)) {
                            nyc nycVar = nznVar.i;
                            if (iD != 2) {
                                i = 4;
                                if (iD == 3 || iD == 4) {
                                    c = 128;
                                    nyyVar = new nyy(new nys(nzpVar.b, nzpVar.a(), "video/mp2t"));
                                } else {
                                    if (iD == 21) {
                                        c = 128;
                                        nyyVar2 = new nyy(new nyq());
                                    } else if (iD == 27) {
                                        c = 128;
                                        nyyVar = new nyy(new nyn(nycVar.a(nzpVar)));
                                    } else if (iD == 36) {
                                        c = 128;
                                        nyyVar = new nyy(new nyp(nycVar.a(nzpVar)));
                                    } else if (iD == 45) {
                                        c = 128;
                                        nyyVar2 = new nyy(new nyt());
                                    } else if (iD == 89) {
                                        c = 128;
                                        nyyVar = new nyy(new nye(nzpVar.d));
                                    } else if (iD == 172) {
                                        c = 128;
                                        nyyVar = new nyy(new nxz(nzpVar.b, nzpVar.a(), "video/mp2t"));
                                    } else if (iD != 257) {
                                        c = 128;
                                        if (iD != 128) {
                                            if (iD == 129) {
                                                nyyVar = new nyy(new nxx(nzpVar.b, nzpVar.a(), "video/mp2t"));
                                            } else if (iD == 138) {
                                                nyyVar = new nyy(new nyd(nzpVar.b, nzpVar.a(), 4096));
                                            } else if (iD != 139) {
                                                switch (iD) {
                                                    case 15:
                                                        nyyVar = new nyy(new nyb(false, nzpVar.b, nzpVar.a(), "video/mp2t"));
                                                        break;
                                                    case 16:
                                                        nyyVar = new nyy(new nyk(nycVar.b(nzpVar)));
                                                        break;
                                                    case 17:
                                                        nyyVar = new nyy(new nyr(nzpVar.b, nzpVar.a()));
                                                        break;
                                                    default:
                                                        switch (iD) {
                                                            case 134:
                                                                nyyVar2 = new nzf(new nyx("application/x-scte35"));
                                                                break;
                                                            case 135:
                                                                break;
                                                            case 136:
                                                                break;
                                                            default:
                                                                nyyVar = null;
                                                                break;
                                                        }
                                                }
                                            } else {
                                                nyyVar = new nyy(new nyd(nzpVar.b, nzpVar.a(), 5408));
                                            }
                                        }
                                    } else {
                                        c = 128;
                                        nyyVar2 = new nzf(new nyx("application/vnd.dvb.ait"));
                                    }
                                    nyyVar = nyyVar2;
                                }
                                sparseIntArray.put(iD2, iD2);
                                sparseArray.put(iD2, nyyVar);
                            } else {
                                c = 128;
                                i = 4;
                            }
                            nyyVar = new nyy(new nyh(nycVar.b(nzpVar), "video/mp2t"));
                            sparseIntArray.put(iD2, iD2);
                            sparseArray.put(iD2, nyyVar);
                        } else {
                            c = 128;
                            i = 4;
                        }
                        i6 = i;
                        mfqVar2 = mfqVar3;
                        i3 = 0;
                        i4 = 3;
                        i5 = 13;
                        i7 = 12;
                    } else {
                        if (iJ2 == i8) {
                            long jR = mfrVar.r();
                            if (jR == 1094921523) {
                                i2 = iJ3;
                                mfqVar = mfqVar2;
                                i11 = 129;
                            } else if (jR == 1161904947) {
                                mfqVar = mfqVar2;
                                i11 = 135;
                                i2 = iJ3;
                            } else if (jR == 1094921524) {
                                i2 = iJ3;
                                mfqVar = mfqVar2;
                                i11 = 172;
                            } else if (jR == 1212503619) {
                                i2 = iJ3;
                                mfqVar = mfqVar2;
                                i11 = 36;
                            } else {
                                i2 = iJ3;
                                mfqVar = mfqVar2;
                            }
                        } else if (iJ2 != 106) {
                            if (iJ2 != 122) {
                                if (iJ2 == 127) {
                                    int iJ4 = mfrVar.j();
                                    if (iJ4 != 21) {
                                        if (iJ4 == 14) {
                                            i11 = 136;
                                        } else if (iJ4 == 33) {
                                            i2 = iJ3;
                                            mfqVar = mfqVar2;
                                            i11 = 139;
                                        }
                                        i2 = iJ3;
                                        mfqVar = mfqVar2;
                                    }
                                } else if (iJ2 == 123) {
                                    i2 = iJ3;
                                    mfqVar = mfqVar2;
                                    i11 = 138;
                                } else if (iJ2 == 10) {
                                    strTrim = mfrVar.y(3).trim();
                                    iJ = mfrVar.j();
                                    i2 = iJ3;
                                    mfqVar = mfqVar2;
                                } else {
                                    int i12 = 3;
                                    if (iJ2 == 89) {
                                        ArrayList arrayList2 = new ArrayList();
                                        while (mfrVar.b < iJ3) {
                                            String strTrim2 = mfrVar.y(i12).trim();
                                            mfrVar.j();
                                            int i13 = iJ3;
                                            byte[] bArr = new byte[4];
                                            mfrVar.F(bArr, 0, 4);
                                            arrayList2.add(new nzo(strTrim2, bArr));
                                            iJ3 = i13;
                                            mfqVar2 = mfqVar2;
                                            i12 = 3;
                                        }
                                        i2 = iJ3;
                                        mfqVar = mfqVar2;
                                        arrayList = arrayList2;
                                        i11 = 89;
                                    } else {
                                        i2 = iJ3;
                                        mfqVar = mfqVar2;
                                        if (iJ2 == 111) {
                                            i11 = 257;
                                        }
                                    }
                                }
                            }
                        }
                        mfrVar.L(i2 - mfrVar.b);
                        mfqVar2 = mfqVar;
                        i8 = 5;
                    }
                }
                mfq mfqVar32 = mfqVar2;
                mfrVar.K(i10);
                nzpVar = new nzp(i11, strTrim, iJ, arrayList, Arrays.copyOfRange(mfrVar.a, i9, i10));
                if (iD != 6) {
                    iD = nzpVar.a;
                }
                iA -= iD3 + 5;
                if (nznVar.c.get(iD2)) {
                }
                i6 = i;
                mfqVar2 = mfqVar32;
                i3 = 0;
                i4 = 3;
                i5 = 13;
                i7 = 12;
            }
            int size = sparseIntArray.size();
            for (int i14 = 0; i14 < size; i14++) {
                int iKeyAt = sparseIntArray.keyAt(i14);
                int iValueAt = sparseIntArray.valueAt(i14);
                nznVar.c.put(iKeyAt, true);
                nznVar.d.put(iValueAt, true);
                nzr nzrVar = (nzr) sparseArray.valueAt(i14);
                if (nzrVar != null) {
                    nzrVar.b(mfyVar, nznVar.e, new nzq(iN, iKeyAt, 8192));
                    nznVar.b.put(iValueAt, nzrVar);
                }
            }
            nznVar.b.remove(this.e);
            nznVar.f = 0;
            nznVar.e.r();
            nznVar.g = true;
        }
    }

    @Override // defpackage.nze
    public final void b(mfy mfyVar, nnu nnuVar, nzq nzqVar) {
    }
}

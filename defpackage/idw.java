package defpackage;

import android.os.Build;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class idw {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:105:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02db A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x032c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:220:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0146 A[PHI: r18 r19 r20 r21 r22 r23 r24 r25 r26
      0x0146: PHI (r18v4 idj) = (r18v3 idj), (r18v6 idj) binds: [B:8:0x0044, B:58:0x0143] A[DONT_GENERATE, DONT_INLINE]
      0x0146: PHI (r19v2 jue) = (r19v1 jue), (r19v4 jue) binds: [B:8:0x0044, B:58:0x0143] A[DONT_GENERATE, DONT_INLINE]
      0x0146: PHI (r20v4 boolean) = (r20v3 boolean), (r20v6 boolean) binds: [B:8:0x0044, B:58:0x0143] A[DONT_GENERATE, DONT_INLINE]
      0x0146: PHI (r21v4 ids) = (r21v3 ids), (r21v6 ids) binds: [B:8:0x0044, B:58:0x0143] A[DONT_GENERATE, DONT_INLINE]
      0x0146: PHI (r22v4 java.lang.Boolean) = (r22v3 java.lang.Boolean), (r22v6 java.lang.Boolean) binds: [B:8:0x0044, B:58:0x0143] A[DONT_GENERATE, DONT_INLINE]
      0x0146: PHI (r23v3 jrw) = (r23v2 jrw), (r23v5 jrw) binds: [B:8:0x0044, B:58:0x0143] A[DONT_GENERATE, DONT_INLINE]
      0x0146: PHI (r24v4 boolean) = (r24v3 boolean), (r24v6 boolean) binds: [B:8:0x0044, B:58:0x0143] A[DONT_GENERATE, DONT_INLINE]
      0x0146: PHI (r25v4 java.lang.Integer) = (r25v3 java.lang.Integer), (r25v6 java.lang.Integer) binds: [B:8:0x0044, B:58:0x0143] A[DONT_GENERATE, DONT_INLINE]
      0x0146: PHI (r26v7 juo) = (r26v6 juo), (r26v9 juo) binds: [B:8:0x0044, B:58:0x0143] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(ViewStructure viewStructure, jse jseVar, AutofillId autofillId, String str, jua juaVar) {
        long j;
        long j2;
        char c;
        long j3;
        jue jueVar;
        jrw jrwVar;
        juo juoVar;
        idj idjVar;
        boolean z;
        ids idsVar;
        Boolean bool;
        boolean z2;
        Integer num;
        jsc jscVarY;
        List list;
        boolean z3;
        boolean z4;
        String strD;
        String[] strArrB;
        String[] strArrB2;
        int i;
        int i2;
        cuu cuuVar;
        jsc jscVarY2 = jseVar.y();
        int i3 = 8;
        Integer num2 = 1;
        if (jscVarY2 != null) {
            cuz cuzVar = jscVarY2.a;
            Object[] objArr = cuzVar.b;
            Object[] objArr2 = cuzVar.c;
            long[] jArr = cuzVar.a;
            j = 128;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i4 = 0;
                idjVar = null;
                jue jueVar2 = null;
                z = false;
                idsVar = null;
                bool = null;
                jrw jrwVar2 = null;
                z2 = false;
                num = null;
                juo juoVar2 = null;
                j2 = 255;
                while (true) {
                    long j4 = jArr[i4];
                    c = 7;
                    j3 = -9187201950435737472L;
                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i5 = 8 - ((~(i4 - length)) >>> 31);
                        for (int i6 = 0; i6 < i5; i6++) {
                            if ((j4 & 255) < 128) {
                                int i7 = (i4 << 3) + i6;
                                Object obj = objArr[i7];
                                Object obj2 = objArr2[i7];
                                jtn jtnVar = (jtn) obj;
                                if (fdbq.f(jtnVar, jte.r)) {
                                    obj2.getClass();
                                    idjVar = (idj) obj2;
                                } else if (fdbq.f(jtnVar, jte.a)) {
                                    obj2.getClass();
                                    CharSequence charSequence = (String) fcva.P((List) obj2);
                                    if (charSequence != null) {
                                        viewStructure.setContentDescription(charSequence);
                                    }
                                } else if (fdbq.f(jtnVar, jte.q)) {
                                    obj2.getClass();
                                    idsVar = (ids) obj2;
                                } else if (fdbq.f(jtnVar, jte.E)) {
                                    obj2.getClass();
                                    juoVar2 = (juo) obj2;
                                } else if (fdbq.f(jtnVar, jte.k)) {
                                    obj2.getClass();
                                    viewStructure.setFocused(((Boolean) obj2).booleanValue());
                                } else if (fdbq.f(jtnVar, jte.N)) {
                                    obj2.getClass();
                                    num = (Integer) obj2;
                                } else if (fdbq.f(jtnVar, jte.J)) {
                                    z2 = true;
                                } else if (fdbq.f(jtnVar, jte.x)) {
                                    obj2.getClass();
                                    jrwVar2 = (jrw) obj2;
                                } else if (fdbq.f(jtnVar, jte.H)) {
                                    obj2.getClass();
                                    bool = (Boolean) obj2;
                                } else if (fdbq.f(jtnVar, jte.I)) {
                                    obj2.getClass();
                                    jueVar2 = (jue) obj2;
                                } else if (fdbq.f(jtnVar, jsa.b)) {
                                    viewStructure.setClickable(true);
                                } else if (fdbq.f(jtnVar, jsa.c)) {
                                    viewStructure.setLongClickable(true);
                                } else if (fdbq.f(jtnVar, jsa.v)) {
                                    viewStructure.setFocusable(true);
                                } else if (fdbq.f(jtnVar, jsa.j)) {
                                    z = true;
                                }
                            }
                            j4 >>= 8;
                        }
                        if (i5 != 8) {
                            break;
                        } else if (i4 == length) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                }
                jueVar = jueVar2;
                jrwVar = jrwVar2;
                juoVar = juoVar2;
            }
            jscVarY = jseVar.y();
            if (jscVarY != null && jscVarY.b && !jscVarY.c) {
                jscVarY = jscVarY.a();
                cuuVar = new cuu(jseVar.F().size());
                cuuVar.i(jseVar.F());
                while (cuuVar.p()) {
                    jse jseVar2 = (jse) cuuVar.a(cuuVar.c - 1);
                    jsc jscVarY3 = jseVar2.y();
                    if (jscVarY3 != null && !jscVarY3.b) {
                        jscVarY.d(jscVarY3);
                        if (!jscVarY3.c) {
                            cuuVar.i(jseVar2.F());
                        }
                    }
                }
            }
            if (jscVarY == null) {
                cuz cuzVar2 = jscVarY.a;
                Object[] objArr3 = cuzVar2.b;
                Object[] objArr4 = cuzVar2.c;
                long[] jArr2 = cuzVar2.a;
                int length2 = jArr2.length - 2;
                if (length2 >= 0) {
                    int i8 = 0;
                    list = null;
                    while (true) {
                        long j5 = jArr2[i8];
                        Object[] objArr5 = objArr3;
                        if ((((~j5) << c) & j5 & j3) != j3) {
                            int i9 = 8 - ((~(i8 - length2)) >>> 31);
                            int i10 = 0;
                            while (i10 < i9) {
                                if ((j5 & j2) < j) {
                                    int i11 = (i8 << 3) + i10;
                                    Object obj3 = objArr5[i11];
                                    Object obj4 = objArr4[i11];
                                    jtn jtnVar2 = (jtn) obj3;
                                    i2 = i3;
                                    if (fdbq.f(jtnVar2, jte.i)) {
                                        viewStructure.setEnabled(false);
                                    } else if (fdbq.f(jtnVar2, jte.A)) {
                                        obj4.getClass();
                                        list = (List) obj4;
                                    }
                                } else {
                                    i2 = i3;
                                }
                                j5 >>= i2;
                                i10++;
                                i3 = i2;
                            }
                            i = i3;
                            if (i9 == i) {
                                break;
                                break;
                            }
                            break;
                        }
                        i = i3;
                        if (i8 == length2) {
                            break;
                        }
                        i8++;
                        i3 = i;
                        objArr3 = objArr5;
                    }
                } else {
                    list = null;
                }
            }
            Integer numValueOf = Integer.valueOf(jseVar.a());
            numValueOf.intValue();
            if (jseVar.z() == null) {
                numValueOf = null;
            }
            int iIntValue = numValueOf == null ? numValueOf.intValue() : -1;
            viewStructure.setAutofillId(autofillId, iIntValue);
            idl.b(viewStructure, iIntValue, str);
            if (idjVar == null && !z) {
                num2 = jueVar == null ? 2 : null;
            }
            if (num2 != null) {
                viewStructure.setAutofillType(num2.intValue());
            }
            if (idsVar != null && (strArrB2 = idt.b(idsVar)) != null) {
                viewStructure.setAutofillHints(strArrB2);
            }
            juaVar.a.b(jseVar.a(), new idv(viewStructure));
            if (bool != null) {
                viewStructure.setSelected(bool.booleanValue());
            }
            if (jueVar == null) {
                idl.a(viewStructure);
                viewStructure.setChecked(jueVar == jue.a);
            } else if (bool != null && (jrwVar == null || !jrw.a(jrwVar.a, 4))) {
                idl.a(viewStructure);
                viewStructure.setChecked(bool.booleanValue());
            }
            int i12 = ids.b;
            String str2 = (String) fcur.H(idt.b(idr.a));
            if (idsVar == null && (strArrB = idt.b(idsVar)) != null) {
                boolean zQ = fcur.Q(strArrB, str2);
                z3 = true;
                boolean z5 = zQ;
                z4 = (z2 || z5) ? z3 : false;
                if (z4) {
                    viewStructure.setDataIsSensitive(z3);
                }
                viewStructure.setVisibility(z3 != jseVar.ap() ? 0 : 4);
                if (list != null) {
                    int size = list.size();
                    String str3 = "";
                    for (int i13 = 0; i13 < size; i13++) {
                        str3 = str3 + ((juo) list.get(i13)).b + '\n';
                    }
                    viewStructure.setText(str3);
                    viewStructure.setClassName("android.widget.TextView");
                }
                if (jseVar.F().isEmpty() && jrwVar != null && (strD = joh.d(jrwVar.a)) != null) {
                    viewStructure.setClassName(strD);
                }
                if (z) {
                    viewStructure.setClassName("android.widget.EditText");
                    if (Build.VERSION.SDK_INT >= 28 && num != null) {
                        viewStructure.setMaxTextLength(num.intValue());
                    }
                    if (juoVar != null) {
                        viewStructure.setAutofillValue(AutofillValue.forText(juoVar.b));
                    }
                    if (z4) {
                        viewStructure.setInputType(129);
                        return;
                    }
                    return;
                }
                return;
            }
            z3 = true;
            if (z2) {
            }
            if (z4) {
            }
            viewStructure.setVisibility(z3 != jseVar.ap() ? 0 : 4);
            if (list != null) {
            }
            if (jseVar.F().isEmpty()) {
                viewStructure.setClassName(strD);
            }
            if (z) {
            }
        } else {
            j = 128;
        }
        j2 = 255;
        c = 7;
        j3 = -9187201950435737472L;
        jueVar = null;
        jrwVar = null;
        juoVar = null;
        idjVar = null;
        z = false;
        idsVar = null;
        bool = null;
        z2 = false;
        num = null;
        jscVarY = jseVar.y();
        if (jscVarY != null) {
            jscVarY = jscVarY.a();
            cuuVar = new cuu(jseVar.F().size());
            cuuVar.i(jseVar.F());
            while (cuuVar.p()) {
            }
        }
        if (jscVarY == null) {
        }
        Integer numValueOf2 = Integer.valueOf(jseVar.a());
        numValueOf2.intValue();
        if (jseVar.z() == null) {
        }
        if (numValueOf2 == null) {
        }
        viewStructure.setAutofillId(autofillId, iIntValue);
        idl.b(viewStructure, iIntValue, str);
        if (idjVar == null) {
            if (jueVar == null) {
            }
        }
        if (num2 != null) {
        }
        if (idsVar != null) {
            viewStructure.setAutofillHints(strArrB2);
        }
        juaVar.a.b(jseVar.a(), new idv(viewStructure));
        if (bool != null) {
        }
        if (jueVar == null) {
        }
        int i122 = ids.b;
        String str22 = (String) fcur.H(idt.b(idr.a));
        if (idsVar == null) {
            z3 = true;
        }
        if (z2) {
        }
        if (z4) {
        }
        viewStructure.setVisibility(z3 != jseVar.ap() ? 0 : 4);
        if (list != null) {
        }
        if (jseVar.F().isEmpty()) {
        }
        if (z) {
        }
    }
}

package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import com.android.vcard.VCardBuilder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class qus extends quh {
    private qpv A;
    private qpv B;
    private qpv C;
    private qpv D;
    private final StringBuilder j;
    private final RectF k;
    private final Matrix l;
    private final Paint m;
    private final Paint n;
    private final Map o;
    private final ctz p;
    private final List q;
    private final qql r;
    private final qof s;
    private final qnm t;
    private qpv u;
    private qpv v;
    private qpv w;
    private qpv x;
    private qpv y;
    private qpv z;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public qus(qof qofVar, qul qulVar) {
        qsz qszVar;
        qsz qszVar2;
        qsy qsyVar;
        qsy qsyVar2;
        super(qofVar, qulVar);
        this.j = new StringBuilder(2);
        this.k = new RectF();
        this.l = new Matrix();
        this.m = new qup();
        this.n = new quq();
        this.o = new HashMap();
        this.p = new ctz();
        this.q = new ArrayList();
        this.s = qofVar;
        this.t = qulVar.b;
        qql qqlVarA = qulVar.p.a();
        this.r = qqlVarA;
        qqlVarA.h(this);
        k(qqlVarA);
        qti qtiVar = qulVar.q;
        if (qtiVar != null && (qsyVar2 = qtiVar.a) != null) {
            qpv qpvVarA = qsyVar2.a();
            this.u = qpvVarA;
            qpvVarA.h(this);
            k(this.u);
        }
        if (qtiVar != null && (qsyVar = qtiVar.b) != null) {
            qpv qpvVarA2 = qsyVar.a();
            this.w = qpvVarA2;
            qpvVarA2.h(this);
            k(this.w);
        }
        if (qtiVar != null && (qszVar2 = qtiVar.c) != null) {
            qpv qpvVarA3 = qszVar2.a();
            this.y = qpvVarA3;
            qpvVarA3.h(this);
            k(this.y);
        }
        if (qtiVar == null || (qszVar = qtiVar.d) == null) {
            return;
        }
        qpv qpvVarA4 = qszVar.a();
        this.A = qpvVarA4;
        qpvVarA4.h(this);
        k(this.A);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final qur s(int i) {
        List list = this.q;
        for (int size = list.size(); size < i; size++) {
            list.add(new qur());
        }
        return (qur) list.get(i - 1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final List t(String str, float f, qsr qsrVar, float f2, float f3, boolean z) {
        float f4;
        float fMeasureText;
        int i = 0;
        float f5 = 0.0f;
        int i2 = 0;
        int i3 = 0;
        boolean z2 = false;
        float f6 = 0.0f;
        int i4 = 0;
        float f7 = 0.0f;
        while (i < str.length()) {
            int i5 = i + 1;
            char cCharAt = str.charAt(i);
            if (z) {
                f4 = 0.0f;
                qss qssVar = (qss) cvy.a(this.t.f, qss.a(cCharAt, qsrVar.a, qsrVar.c));
                if (qssVar != null) {
                    fMeasureText = ((float) qssVar.b) * f2 * qwz.a();
                } else {
                    i = i5;
                }
            } else {
                f4 = 0.0f;
                fMeasureText = this.m.measureText(str.substring(i, i5));
            }
            float f8 = fMeasureText + f3;
            if (cCharAt == ' ') {
                z2 = true;
                f7 = f8;
            } else {
                if (z2) {
                    f6 = f8;
                    i4 = i;
                } else {
                    f6 += f8;
                }
                z2 = false;
            }
            f5 += f8;
            if (f > f4 && f5 >= f && cCharAt != ' ') {
                i2++;
                qur qurVarS = s(i2);
                if (i4 == i3) {
                    qurVarS.a(str.substring(i3, i).trim(), (f5 - f8) - ((r10.length() - r8.length()) * f7));
                    f5 = f8;
                    f6 = f5;
                    i3 = i;
                    i4 = i3;
                } else {
                    qurVarS.a(str.substring(i3, i4 - 1).trim(), ((f5 - f6) - ((r3.length() - r5.length()) * f7)) - f7);
                    f5 = f6;
                    i3 = i4;
                }
            }
            i = i5;
        }
        if (f5 > 0.0f) {
            i2++;
            s(i2).a(str.substring(i3), f5);
        }
        return this.q.subList(0, i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void u(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void v(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final List w(String str) {
        return Arrays.asList(str.replaceAll(VCardBuilder.VCARD_END_OF_LINE, "\r").replaceAll("\u0003", "\r").replaceAll("\n", "\r").split("\r"));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void x(Canvas canvas, qsq qsqVar, int i, float f) {
        PointF pointF = qsqVar.k;
        PointF pointF2 = qsqVar.l;
        float fA = qwz.a();
        float f2 = pointF == null ? 0.0f : (qsqVar.e * fA) + pointF.y;
        float f3 = i * qsqVar.e * fA;
        float f4 = pointF == null ? 0.0f : pointF.x;
        float f5 = pointF2 != null ? pointF2.x : 0.0f;
        int i2 = qsqVar.m;
        int i3 = i2 - 1;
        if (i2 == 0) {
            throw null;
        }
        float f6 = f3 + f2;
        if (i3 == 0) {
            canvas.translate(f4, f6);
        } else if (i3 == 1) {
            canvas.translate((f4 + f5) - f, f6);
        } else {
            if (i3 != 2) {
                return;
            }
            canvas.translate((f4 + (f5 / 2.0f)) - (f / 2.0f), f6);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.quh, defpackage.qsu
    public final void a(Object obj, qxc qxcVar) {
        super.a(obj, qxcVar);
        if (obj == qok.a) {
            qpv qpvVar = this.v;
            if (qpvVar != null) {
                m(qpvVar);
            }
            if (qxcVar == null) {
                this.v = null;
                return;
            }
            qqn qqnVar = new qqn(qxcVar);
            this.v = qqnVar;
            qqnVar.h(this);
            k(this.v);
            return;
        }
        if (obj == qok.b) {
            qpv qpvVar2 = this.x;
            if (qpvVar2 != null) {
                m(qpvVar2);
            }
            if (qxcVar == null) {
                this.x = null;
                return;
            }
            qqn qqnVar2 = new qqn(qxcVar);
            this.x = qqnVar2;
            qqnVar2.h(this);
            k(this.x);
            return;
        }
        if (obj == qok.s) {
            qpv qpvVar3 = this.z;
            if (qpvVar3 != null) {
                m(qpvVar3);
            }
            if (qxcVar == null) {
                this.z = null;
                return;
            }
            qqn qqnVar3 = new qqn(qxcVar);
            this.z = qqnVar3;
            qqnVar3.h(this);
            k(this.z);
            return;
        }
        if (obj == qok.t) {
            qpv qpvVar4 = this.B;
            if (qpvVar4 != null) {
                m(qpvVar4);
            }
            if (qxcVar == null) {
                this.B = null;
                return;
            }
            qqn qqnVar4 = new qqn(qxcVar);
            this.B = qqnVar4;
            qqnVar4.h(this);
            k(this.B);
            return;
        }
        if (obj == qok.F) {
            qpv qpvVar5 = this.C;
            if (qpvVar5 != null) {
                m(qpvVar5);
            }
            if (qxcVar == null) {
                this.C = null;
                return;
            }
            qqn qqnVar5 = new qqn(qxcVar);
            this.C = qqnVar5;
            qqnVar5.h(this);
            k(this.C);
            return;
        }
        if (obj != qok.M) {
            if (obj == qok.O) {
                this.r.d = new qqk(new qxb(), qxcVar, new qsq());
                return;
            }
            return;
        }
        qpv qpvVar6 = this.D;
        if (qpvVar6 != null) {
            m(qpvVar6);
        }
        if (qxcVar == null) {
            this.D = null;
            return;
        }
        qqn qqnVar6 = new qqn(qxcVar);
        this.D = qqnVar6;
        qqnVar6.h(this);
        k(this.D);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.quh, defpackage.qpa
    public final void c(RectF rectF, Matrix matrix, boolean z) {
        super.c(rectF, matrix, z);
        qnm qnmVar = this.t;
        rectF.set(0.0f, 0.0f, qnmVar.i.width(), qnmVar.i.height());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:101:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0127  */
    @Override // defpackage.quh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l(Canvas canvas, Matrix matrix, int i) {
        float f;
        Typeface typeface;
        int i2;
        float fFloatValue;
        int size;
        int i3;
        qsr qsrVar;
        String string;
        float fFloatValue2;
        int i4;
        int i5;
        int i6;
        int i7;
        List list;
        qus qusVar = this;
        qsq qsqVar = (qsq) qusVar.r.e();
        qnm qnmVar = qusVar.t;
        qsr qsrVar2 = (qsr) qnmVar.d.get(qsqVar.b);
        if (qsrVar2 == null) {
            return;
        }
        canvas.save();
        canvas.concat(matrix);
        qpv qpvVar = qusVar.v;
        if (qpvVar != null) {
            qusVar.m.setColor(((Integer) qpvVar.e()).intValue());
        } else {
            qpv qpvVar2 = qusVar.u;
            if (qpvVar2 != null) {
                qusVar.m.setColor(((Integer) qpvVar2.e()).intValue());
            } else {
                qusVar.m.setColor(qsqVar.g);
            }
        }
        qpv qpvVar3 = qusVar.x;
        if (qpvVar3 != null) {
            qusVar.n.setColor(((Integer) qpvVar3.e()).intValue());
        } else {
            qpv qpvVar4 = qusVar.w;
            if (qpvVar4 != null) {
                qusVar.n.setColor(((Integer) qpvVar4.e()).intValue());
            } else {
                qusVar.n.setColor(qsqVar.h);
            }
        }
        qpv qpvVar5 = qusVar.g.e;
        int iIntValue = ((qpvVar5 == null ? 100 : ((Integer) qpvVar5.e()).intValue()) * 255) / 100;
        Paint paint = qusVar.m;
        paint.setAlpha(iIntValue);
        Paint paint2 = qusVar.n;
        paint2.setAlpha(iIntValue);
        qpv qpvVar6 = qusVar.z;
        if (qpvVar6 != null) {
            paint2.setStrokeWidth(((Float) qpvVar6.e()).floatValue());
        } else {
            qpv qpvVar7 = qusVar.y;
            if (qpvVar7 != null) {
                paint2.setStrokeWidth(((Float) qpvVar7.e()).floatValue());
            } else {
                paint2.setStrokeWidth(qsqVar.i * qwz.a());
            }
        }
        qof qofVar = qusVar.s;
        if (qofVar.a.f.c() > 0) {
            qpv qpvVar8 = qusVar.C;
            float fFloatValue3 = (qpvVar8 != null ? ((Float) qpvVar8.e()).floatValue() : qsqVar.c) / 100.0f;
            qwz.c(matrix);
            List listW = w(qsqVar.a);
            int size2 = listW.size();
            float f2 = qsqVar.d / 10.0f;
            qpv qpvVar9 = qusVar.B;
            if (qpvVar9 != null) {
                fFloatValue2 = ((Float) qpvVar9.e()).floatValue();
            } else {
                qpv qpvVar10 = qusVar.A;
                if (qpvVar10 != null) {
                    fFloatValue2 = ((Float) qpvVar10.e()).floatValue();
                }
                i4 = 0;
                int i8 = -1;
                while (i4 < size2) {
                    String str = (String) listW.get(i4);
                    PointF pointF = qsqVar.l;
                    int i9 = size2;
                    float f3 = f2;
                    float f4 = fFloatValue3;
                    float f5 = pointF == null ? 0.0f : pointF.x;
                    int i10 = i4;
                    List listT = qusVar.t(str, f5, qsrVar2, f4, f3, true);
                    int i11 = 0;
                    while (i11 < listT.size()) {
                        qur qurVar = (qur) listT.get(i11);
                        int i12 = i8 + 1;
                        canvas.save();
                        List list2 = listT;
                        x(canvas, qsqVar, i12, qurVar.b);
                        String str2 = qurVar.a;
                        int i13 = i11;
                        int i14 = 0;
                        while (i14 < str2.length()) {
                            String str3 = str2;
                            float f6 = f3;
                            qss qssVar = (qss) cvy.a(qnmVar.f, qss.a(str2.charAt(i14), qsrVar2.a, qsrVar2.c));
                            if (qssVar == null) {
                                i5 = i14;
                                i6 = i10;
                                i7 = i12;
                            } else {
                                Map map = qusVar.o;
                                if (map.containsKey(qssVar)) {
                                    list = (List) map.get(qssVar);
                                    i5 = i14;
                                    i6 = i10;
                                    i7 = i12;
                                } else {
                                    List list3 = qssVar.a;
                                    i5 = i14;
                                    int size3 = list3.size();
                                    i6 = i10;
                                    ArrayList arrayList = new ArrayList(size3);
                                    i7 = i12;
                                    int i15 = 0;
                                    while (i15 < size3) {
                                        arrayList.add(new qoz(qofVar, qusVar, (qua) list3.get(i15), qnmVar));
                                        i15++;
                                        size3 = size3;
                                        list3 = list3;
                                    }
                                    map.put(qssVar, arrayList);
                                    list = arrayList;
                                }
                                int i16 = 0;
                                while (i16 < list.size()) {
                                    Path pathI = ((qoz) list.get(i16)).i();
                                    pathI.computeBounds(qusVar.k, false);
                                    Matrix matrix2 = qusVar.l;
                                    matrix2.reset();
                                    List list4 = list;
                                    matrix2.preTranslate(0.0f, (-qsqVar.f) * qwz.a());
                                    matrix2.preScale(f4, f4);
                                    pathI.transform(matrix2);
                                    if (qsqVar.j) {
                                        v(pathI, paint, canvas);
                                        v(pathI, paint2, canvas);
                                    } else {
                                        v(pathI, paint2, canvas);
                                        v(pathI, paint, canvas);
                                    }
                                    i16++;
                                    list = list4;
                                }
                                canvas.translate((((float) qssVar.b) * f4 * qwz.a()) + f6, 0.0f);
                            }
                            i14 = i5 + 1;
                            str2 = str3;
                            f3 = f6;
                            i10 = i6;
                            i12 = i7;
                        }
                        canvas.restore();
                        i11 = i13 + 1;
                        listT = list2;
                        i8 = i12;
                    }
                    float f7 = f3;
                    i4 = i10 + 1;
                    fFloatValue3 = f4;
                    size2 = i9;
                    f2 = f7;
                }
            }
            f2 += fFloatValue2;
            i4 = 0;
            int i82 = -1;
            while (i4 < size2) {
            }
        } else {
            qpv qpvVar11 = qusVar.D;
            if (qpvVar11 == null || (typeface = (Typeface) qpvVar11.e()) == null) {
                qsn qsnVarF = qofVar.f();
                if (qsnVarF != null) {
                    String str4 = qsrVar2.a;
                    String str5 = qsrVar2.c;
                    qsx qsxVar = qsnVarF.a;
                    qsxVar.a = str4;
                    qsxVar.b = str5;
                    Map map2 = qsnVarF.b;
                    Typeface typeface2 = (Typeface) map2.get(qsxVar);
                    if (typeface2 != null) {
                        f = 10.0f;
                        typeface = typeface2;
                    } else {
                        Map map3 = qsnVarF.c;
                        Typeface typefaceCreateFromAsset = (Typeface) map3.get(str4);
                        if (typefaceCreateFromAsset == null && (typefaceCreateFromAsset = qsrVar2.d) == null) {
                            f = 10.0f;
                            typefaceCreateFromAsset = Typeface.createFromAsset(qsnVarF.d, "fonts/" + str4 + qsnVarF.e);
                            map3.put(str4, typefaceCreateFromAsset);
                        } else {
                            f = 10.0f;
                        }
                        boolean zContains = str5.contains("Italic");
                        boolean zContains2 = str5.contains("Bold");
                        if (!zContains) {
                            i2 = !zContains ? 2 : zContains2 ? 1 : 0;
                            if (typefaceCreateFromAsset.getStyle() != i2) {
                                typefaceCreateFromAsset = Typeface.create(typefaceCreateFromAsset, i2);
                            }
                            map2.put(qsxVar, typefaceCreateFromAsset);
                            typeface = typefaceCreateFromAsset;
                        } else if (zContains2) {
                            i2 = 3;
                            if (typefaceCreateFromAsset.getStyle() != i2) {
                            }
                            map2.put(qsxVar, typefaceCreateFromAsset);
                            typeface = typefaceCreateFromAsset;
                        } else {
                            zContains2 = false;
                            if (!zContains) {
                            }
                            if (typefaceCreateFromAsset.getStyle() != i2) {
                            }
                            map2.put(qsxVar, typefaceCreateFromAsset);
                            typeface = typefaceCreateFromAsset;
                        }
                    }
                } else {
                    f = 10.0f;
                    typeface = null;
                }
                if (typeface == null) {
                    typeface = qsrVar2.d;
                }
            } else {
                f = 10.0f;
            }
            if (typeface != null) {
                String str6 = qsqVar.a;
                paint.setTypeface(typeface);
                qpv qpvVar12 = qusVar.C;
                float fFloatValue4 = qpvVar12 != null ? ((Float) qpvVar12.e()).floatValue() : qsqVar.c;
                paint.setTextSize(qwz.a() * fFloatValue4);
                paint2.setTypeface(paint.getTypeface());
                paint2.setTextSize(paint.getTextSize());
                float f8 = qsqVar.d / f;
                qpv qpvVar13 = qusVar.B;
                if (qpvVar13 != null) {
                    fFloatValue = ((Float) qpvVar13.e()).floatValue();
                } else {
                    qpv qpvVar14 = qusVar.A;
                    if (qpvVar14 != null) {
                        fFloatValue = ((Float) qpvVar14.e()).floatValue();
                    }
                    float fA = ((f8 * qwz.a()) * fFloatValue4) / 100.0f;
                    List listW2 = w(str6);
                    size = listW2.size();
                    i3 = 0;
                    int i17 = -1;
                    while (i3 < size) {
                        String str7 = (String) listW2.get(i3);
                        PointF pointF2 = qsqVar.l;
                        List listT2 = qusVar.t(str7, pointF2 == null ? 0.0f : pointF2.x, qsrVar2, 0.0f, fA, false);
                        int i18 = 0;
                        while (i18 < listT2.size()) {
                            qur qurVar2 = (qur) listT2.get(i18);
                            int i19 = i17 + 1;
                            canvas.save();
                            x(canvas, qsqVar, i19, qurVar2.b);
                            String str8 = qurVar2.a;
                            int length = 0;
                            while (length < str8.length()) {
                                int iCodePointAt = str8.codePointAt(length);
                                List list5 = listT2;
                                int i20 = i18;
                                int iCharCount = length + Character.charCount(iCodePointAt);
                                while (true) {
                                    if (iCharCount >= str8.length()) {
                                        qsrVar = qsrVar2;
                                        break;
                                    }
                                    int iCodePointAt2 = str8.codePointAt(iCharCount);
                                    qsrVar = qsrVar2;
                                    if (Character.getType(iCodePointAt2) != 16 && Character.getType(iCodePointAt2) != 27 && Character.getType(iCodePointAt2) != 6 && Character.getType(iCodePointAt2) != 28 && Character.getType(iCodePointAt2) != 8 && Character.getType(iCodePointAt2) != 19) {
                                        break;
                                    }
                                    iCharCount += Character.charCount(iCodePointAt2);
                                    iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
                                    qsrVar2 = qsrVar;
                                }
                                ctz ctzVar = qusVar.p;
                                float f9 = fA;
                                int i21 = i19;
                                long j = iCodePointAt;
                                if (ctzVar.j(j)) {
                                    string = (String) ctzVar.d(j);
                                } else {
                                    StringBuilder sb = qusVar.j;
                                    sb.setLength(0);
                                    int iCharCount2 = length;
                                    while (iCharCount2 < iCharCount) {
                                        int i22 = iCharCount;
                                        int iCodePointAt3 = str8.codePointAt(iCharCount2);
                                        sb.appendCodePoint(iCodePointAt3);
                                        iCharCount2 += Character.charCount(iCodePointAt3);
                                        iCharCount = i22;
                                    }
                                    string = sb.toString();
                                    ctzVar.h(j, string);
                                }
                                length += string.length();
                                if (qsqVar.j) {
                                    u(string, paint, canvas);
                                    u(string, paint2, canvas);
                                } else {
                                    u(string, paint2, canvas);
                                    u(string, paint, canvas);
                                }
                                canvas.translate(paint.measureText(string) + f9, 0.0f);
                                qusVar = this;
                                listT2 = list5;
                                fA = f9;
                                i19 = i21;
                                i18 = i20;
                                qsrVar2 = qsrVar;
                            }
                            i17 = i19;
                            canvas.restore();
                            i18++;
                            qsrVar2 = qsrVar2;
                            qusVar = this;
                        }
                        i3++;
                        qusVar = this;
                        qsrVar2 = qsrVar2;
                    }
                }
                f8 += fFloatValue;
                float fA2 = ((f8 * qwz.a()) * fFloatValue4) / 100.0f;
                List listW22 = w(str6);
                size = listW22.size();
                i3 = 0;
                int i172 = -1;
                while (i3 < size) {
                }
            }
        }
        canvas.restore();
    }
}

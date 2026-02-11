package defpackage;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class qqi extends qpv {
    public List e;
    private final qty f;
    private final Path g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public qqi(List list) {
        super(list);
        this.f = new qty();
        this.g = new Path();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:128:0x019f */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:81:0x021d */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0344  */
    /* JADX WARN: Type inference failed for: r10v10, types: [int] */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13, types: [int] */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16, types: [int] */
    /* JADX WARN: Type inference failed for: r10v32 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [int] */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v42 */
    /* JADX WARN: Type inference failed for: r9v43 */
    @Override // defpackage.qpv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ Object f(qxa qxaVar, float f) {
        int i;
        PointF pointF;
        int i2;
        int i3;
        PointF pointF2;
        int i4;
        qty qtyVar;
        boolean z;
        int i5;
        qty qtyVar2 = (qty) qxaVar.b;
        qty qtyVar3 = (qty) qxaVar.c;
        qty qtyVar4 = this.f;
        if (qtyVar4.b == null) {
            qtyVar4.b = new PointF();
        }
        boolean z2 = false;
        qtyVar4.c = qtyVar2.c || qtyVar3.c;
        List list = qtyVar2.a;
        int size = list.size();
        List list2 = qtyVar3.a;
        if (size != list2.size()) {
            qws.a("Curves must have the same number of control points. Shape 1: " + list.size() + "\tShape 2: " + list2.size());
        }
        int iMin = Math.min(list.size(), list2.size());
        List list3 = qtyVar4.a;
        if (list3.size() < iMin) {
            for (int size2 = list3.size(); size2 < iMin; size2++) {
                list3.add(new qsp());
            }
        } else if (list3.size() > iMin) {
            int size3 = list3.size();
            while (true) {
                size3--;
                if (size3 < iMin) {
                    break;
                }
                list3.remove(list3.size() - 1);
            }
        }
        PointF pointF3 = qtyVar2.b;
        PointF pointF4 = qtyVar3.b;
        float f2 = pointF3.x;
        float f3 = pointF4.x;
        PointF pointF5 = qwu.a;
        float f4 = pointF3.y;
        qtyVar4.a(f2 + ((f3 - f2) * f), f4 + ((pointF4.y - f4) * f));
        int size4 = list3.size();
        while (true) {
            size4--;
            if (size4 < 0) {
                break;
            }
            qsp qspVar = (qsp) list.get(size4);
            qsp qspVar2 = (qsp) list2.get(size4);
            PointF pointF6 = qspVar.a;
            PointF pointF7 = qspVar.b;
            PointF pointF8 = qspVar.c;
            PointF pointF9 = qspVar2.a;
            PointF pointF10 = qspVar2.b;
            PointF pointF11 = qspVar2.c;
            qsp qspVar3 = (qsp) list3.get(size4);
            float f5 = pointF6.x;
            float f6 = f5 + ((pointF9.x - f5) * f);
            float f7 = pointF6.y;
            qspVar3.a(f6, f7 + ((pointF9.y - f7) * f));
            qsp qspVar4 = (qsp) list3.get(size4);
            float f8 = pointF7.x;
            float f9 = f8 + ((pointF10.x - f8) * f);
            float f10 = pointF7.y;
            qspVar4.b(f9, f10 + ((pointF10.y - f10) * f));
            qsp qspVar5 = (qsp) list3.get(size4);
            float f11 = pointF8.x;
            float f12 = f11 + ((pointF11.x - f11) * f);
            float f13 = pointF8.y;
            qspVar5.c(f12, f13 + ((pointF11.y - f13) * f));
        }
        List list4 = this.e;
        if (list4 != null) {
            int size5 = list4.size() - 1;
            while (size5 >= 0) {
                qpm qpmVar = (qpm) this.e.get(size5);
                List list5 = qtyVar4.a;
                if (list5.size() > 2) {
                    float fFloatValue = ((Float) qpmVar.a.e()).floatValue();
                    if (fFloatValue != 0.0f) {
                        boolean z3 = qtyVar4.c;
                        int size6 = list5.size() - 1;
                        ?? r10 = z2;
                        while (size6 >= 0) {
                            qsp qspVar6 = (qsp) list5.get(size6);
                            int i6 = size6 - 1;
                            qsp qspVar7 = (qsp) list5.get(qpm.a(i6, list5.size()));
                            PointF pointF12 = (size6 != 0 || z3) ? qspVar7.c : qtyVar4.b;
                            int i7 = (((size6 != 0 || z3) ? qspVar7.b : pointF12).equals(pointF12) && qspVar6.a.equals(pointF12) && !((qtyVar4.c || size6 != 0 || list5.size() + (-1) != 0) ? z2 : true)) ? r10 + 2 : r10 + 1;
                            size6 = i6;
                            r10 = i7;
                        }
                        qty qtyVar5 = qpmVar.b;
                        if (qtyVar5 == null || qtyVar5.a.size() != r10) {
                            ArrayList arrayList = new ArrayList((int) r10);
                            for (?? r11 = z2; r11 < r10; r11++) {
                                arrayList.add(new qsp());
                            }
                            qpmVar.b = new qty(new PointF(0.0f, 0.0f), z2, arrayList);
                        }
                        qty qtyVar6 = qpmVar.b;
                        qtyVar6.c = z3;
                        qtyVar6.a(qtyVar4.b.x, qtyVar4.b.y);
                        ?? r7 = qtyVar6.a;
                        boolean z4 = qtyVar4.c;
                        boolean z5 = z2;
                        ?? r102 = z5;
                        ?? r9 = z5;
                        while (r9 < list5.size()) {
                            int i8 = r102 + 1;
                            int i9 = r102 - 1;
                            qsp qspVar8 = (qsp) list5.get(r9 == true ? 1 : 0);
                            qsp qspVar9 = (qsp) list5.get(qpm.a((r9 == true ? 1 : 0) - 1, list5.size()));
                            qsp qspVar10 = (qsp) list5.get(qpm.a((r9 == true ? 1 : 0) - 2, list5.size()));
                            int i10 = r9;
                            if (r9 != 0) {
                                pointF = qspVar9.c;
                                i2 = i10;
                            } else if (z4) {
                                i10 = 0;
                                pointF = qspVar9.c;
                                i2 = i10;
                            } else {
                                pointF = qtyVar4.b;
                                i2 = 0;
                            }
                            if (i2 != 0) {
                                i3 = size5;
                                pointF2 = qspVar9.b;
                                i4 = i2;
                            } else if (z4) {
                                i2 = 0;
                                i3 = size5;
                                pointF2 = qspVar9.b;
                                i4 = i2;
                            } else {
                                i3 = size5;
                                pointF2 = pointF;
                                i4 = 0;
                            }
                            List list6 = list5;
                            PointF pointF13 = qspVar8.a;
                            PointF pointF14 = qspVar10.c;
                            PointF pointF15 = qspVar8.c;
                            float f14 = fFloatValue;
                            boolean z6 = !qtyVar4.c && i4 == 0 && list6.size() + (-1) == 0;
                            if (pointF2.equals(pointF) && pointF13.equals(pointF) && !z6) {
                                float f15 = pointF.x - pointF14.x;
                                float f16 = pointF.y - pointF14.y;
                                float f17 = pointF15.x - pointF.x;
                                qtyVar = qtyVar4;
                                float f18 = pointF15.y - pointF.y;
                                boolean z7 = z4;
                                i5 = i4;
                                double d = f15;
                                z = z7;
                                float fHypot = (float) Math.hypot(d, f16);
                                float fHypot2 = (float) Math.hypot(f17, f18);
                                float fMin = Math.min(f14 / fHypot, 0.5f);
                                float fMin2 = Math.min(f14 / fHypot2, 0.5f);
                                float f19 = pointF.x + ((pointF14.x - pointF.x) * fMin);
                                float f20 = pointF.y + ((pointF14.y - pointF.y) * fMin);
                                float f21 = pointF.x + ((pointF15.x - pointF.x) * fMin2);
                                float f22 = pointF.y + ((pointF15.y - pointF.y) * fMin2);
                                float f23 = f19 - pointF.x;
                                float f24 = f20 - pointF.y;
                                float f25 = f21 - pointF.x;
                                float f26 = f22 - pointF.y;
                                qsp qspVar11 = (qsp) r7.get(qpm.a(i9, r7.size()));
                                qsp qspVar12 = (qsp) r7.get(r102);
                                qspVar11.b(f19, f20);
                                qspVar11.c(f19, f20);
                                if (i5 == 0) {
                                    qtyVar6.a(f19, f20);
                                }
                                qspVar12.a(f19 - (f23 * 0.5519f), f20 - (f24 * 0.5519f));
                                qsp qspVar13 = (qsp) r7.get(i8);
                                qspVar12.b(f21 - (f25 * 0.5519f), f22 - (f26 * 0.5519f));
                                qspVar12.c(f21, f22);
                                qspVar13.a(f21, f22);
                                r102 += 2;
                            } else {
                                qtyVar = qtyVar4;
                                z = z4;
                                i5 = i4;
                                qsp qspVar14 = (qsp) r7.get(qpm.a(i9, r7.size()));
                                qsp qspVar15 = (qsp) r7.get(r102);
                                PointF pointF16 = qspVar9.b;
                                qspVar14.b(pointF16.x, pointF16.y);
                                PointF pointF17 = qspVar9.c;
                                qspVar14.c(pointF17.x, pointF17.y);
                                qspVar15.a(pointF13.x, pointF13.y);
                                r102 = i8;
                            }
                            z4 = z;
                            list5 = list6;
                            fFloatValue = f14;
                            qtyVar4 = qtyVar;
                            size5 = i3;
                            r9 = i5 + 1;
                        }
                        i = size5;
                        qtyVar4 = qtyVar6;
                    } else {
                        i = size5;
                        qtyVar4 = qtyVar4;
                    }
                }
                size5 = i - 1;
                z2 = false;
            }
        }
        Path path = this.g;
        path.reset();
        PointF pointF18 = qtyVar4.b;
        path.moveTo(pointF18.x, pointF18.y);
        PointF pointF19 = qwu.a;
        pointF19.set(pointF18.x, pointF18.y);
        int i11 = 0;
        while (true) {
            List list7 = qtyVar4.a;
            if (i11 >= list7.size()) {
                break;
            }
            qsp qspVar16 = (qsp) list7.get(i11);
            PointF pointF20 = qspVar16.a;
            PointF pointF21 = qspVar16.b;
            PointF pointF22 = qspVar16.c;
            if (pointF20.equals(pointF19) && pointF21.equals(pointF22)) {
                path.lineTo(pointF22.x, pointF22.y);
            } else {
                path.cubicTo(pointF20.x, pointF20.y, pointF21.x, pointF21.y, pointF22.x, pointF22.y);
            }
            pointF19.set(pointF22.x, pointF22.y);
            i11++;
        }
        if (qtyVar4.c) {
            path.close();
        }
        return path;
    }
}

package defpackage;

import android.content.ClipDescription;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.compose.ui.platform.AndroidComposeView;
import com.google.android.apps.messaging.R;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes.dex */
final class jij extends lhj {
    final /* synthetic */ jir a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public jij(jir jirVar) {
        this.a = jirVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:150:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x036e A[PHI: r21
      0x036e: PHI (r21v3 boolean) = (r21v2 boolean), (r21v4 boolean) binds: [B:163:0x035f, B:167:0x036c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0503  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0510  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x05e5  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x05f3  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0655  */
    /* JADX WARN: Removed duplicated region for block: B:456:0x09eb  */
    @Override // defpackage.lhj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final lhg a(int i) {
        jsn jsnVar;
        jrt jrtVar;
        jrn jrnVar;
        Resources resources;
        jrn jrnVar2;
        jrn jrnVar3;
        String strO;
        ArrayList arrayList;
        CharSequence charSequenceE;
        jrv jrvVar;
        jro jroVar;
        int i2;
        Bundle bundle;
        lhg lhgVarR;
        View viewA;
        int i3;
        cuq cuqVar;
        jro jroVar2;
        jrn jrnVar4;
        List list;
        jcr jcrVarA;
        jsc jscVarY;
        ClipDescription primaryClipDescription;
        boolean z;
        jsl jslVar;
        lvc lvcVarP;
        jir jirVar = this.a;
        AndroidComposeView androidComposeView = jirVar.b;
        jhd jhdVarE = androidComposeView.E();
        if (((jhdVarE == null || (lvcVarP = jhdVarE.a.P()) == null) ? null : lvcVarP.a()) == lvb.a || (jsnVar = (jsn) jirVar.q().a(i)) == null) {
            lhgVarR = jirVar.r();
        } else {
            jsl jslVar2 = jsnVar.a;
            jsc jscVarF = jslVar2.f();
            jtn jtnVar = jte.n;
            boolean zF = fdbq.f(jsd.a(jscVarF, jtnVar), true);
            if (!zF || jirVar.E()) {
                lhg lhgVarB = lhg.b();
                if (Build.VERSION.SDK_INT >= 34) {
                    lhgVarB.a.setAccessibilityDataSensitive(zF);
                } else {
                    lhgVarB.n(64, zF);
                }
                if (i == -1) {
                    Object parentForAccessibility = androidComposeView.getParentForAccessibility();
                    lhgVarB.K(parentForAccessibility instanceof View ? (View) parentForAccessibility : null);
                } else {
                    jsl jslVarH = jslVar2.h();
                    Integer numValueOf = jslVarH != null ? Integer.valueOf(jslVarH.e) : null;
                    if (numValueOf == null) {
                        itw.b(a.e(i, "semanticsNode ", " has null parent"));
                        throw new fcta();
                    }
                    jso jsoVar = androidComposeView.q;
                    int iIntValue = numValueOf.intValue();
                    if (iIntValue == jsoVar.a().e) {
                        iIntValue = -1;
                    }
                    lhgVarB.L(androidComposeView, iIntValue);
                }
                lhgVarB.Q(androidComposeView, i);
                lhgVarB.p(jirVar.n(jsnVar));
                Resources resources2 = androidComposeView.getContext().getResources();
                lhgVarB.s("android.view.View");
                jsc jscVar = jslVar2.c;
                jtn jtnVar2 = jte.E;
                if (jscVar.f(jtnVar2)) {
                    lhgVarB.s("android.widget.EditText");
                }
                if (jscVar.f(jte.A)) {
                    lhgVarB.s("android.widget.TextView");
                }
                jtn jtnVar3 = jte.x;
                jrw jrwVar = (jrw) jsd.a(jscVar, jtnVar3);
                if (jrwVar != null && (jslVar2.d || jslVar2.j().isEmpty())) {
                    int i4 = jrwVar.a;
                    if (jrw.a(i4, 4)) {
                        lhgVarB.M(resources2.getString(R.string.tab));
                    } else if (jrw.a(i4, 2)) {
                        lhgVarB.M(resources2.getString(R.string.switch_role));
                    } else {
                        boolean zA = jrw.a(i4, 5);
                        String strD = joh.d(i4);
                        if (!zA || jslVar2.k() || jscVar.b) {
                            lhgVarB.s(strD);
                        }
                    }
                }
                lhgVarB.I(androidComposeView.getContext().getPackageName());
                boolean zB = jsp.b(jslVar2);
                AccessibilityNodeInfo accessibilityNodeInfo = lhgVarB.a;
                accessibilityNodeInfo.setImportantForAccessibility(zB);
                boolean zE = jirVar.E();
                List listJ = jslVar2.j();
                int size = listJ.size();
                int i5 = 0;
                int i6 = 0;
                while (i5 < size) {
                    int i7 = i5;
                    jsl jslVar3 = (jsl) listJ.get(i5);
                    List list2 = listJ;
                    ctj ctjVarQ = jirVar.q();
                    int i8 = size;
                    int i9 = jslVar3.e;
                    if (ctjVarQ.b(i9)) {
                        kkt kktVar = (kkt) androidComposeView.F().b.get(jslVar3.b);
                        if (i9 != -1) {
                            if (kktVar != null) {
                                accessibilityNodeInfo.addChild(kktVar);
                            } else {
                                jsn jsnVar2 = (jsn) jirVar.q().a(i9);
                                boolean zF2 = (jsnVar2 == null || (jslVar = jsnVar2.a) == null) ? false : fdbq.f(jsd.a(jslVar.f(), jtnVar), true);
                                if (zE || !zF2) {
                                    lhgVarB.j(androidComposeView, i9);
                                }
                            }
                            jirVar.D.d(i9, i6);
                            i6++;
                        }
                    }
                    i5 = i7 + 1;
                    listJ = list2;
                    size = i8;
                }
                if (i == jirVar.i) {
                    lhgVarB.m(true);
                    lhgVarB.i(lhd.c);
                } else {
                    lhgVarB.m(false);
                    lhgVarB.i(lhd.b);
                }
                jirVar.z(jslVar2, lhgVarB);
                jtn jtnVar4 = jte.K;
                if (jscVar.f(jtnVar4)) {
                    accessibilityNodeInfo.setContentInvalid(true);
                    lhgVarB.z((CharSequence) jsd.a(jscVar, jtnVar4));
                }
                lhgVarB.R(jiv.c(jslVar2, resources2));
                lhgVarB.q(jiv.e(jslVar2));
                jue jueVar = (jue) jsd.a(jscVar, jte.I);
                if (jueVar != null) {
                    if (jueVar == jue.a) {
                        lhgVarB.r(true);
                    } else if (jueVar == jue.b) {
                        lhgVarB.r(false);
                    }
                }
                jtn jtnVar5 = jte.H;
                Boolean bool = (Boolean) jsd.a(jscVar, jtnVar5);
                if (bool != null) {
                    boolean zBooleanValue = bool.booleanValue();
                    if (jrwVar != null && jrw.a(jrwVar.a, 4)) {
                        accessibilityNodeInfo.setSelected(zBooleanValue);
                    } else {
                        lhgVarB.r(zBooleanValue);
                    }
                }
                if (!jscVar.b || jslVar2.j().isEmpty()) {
                    List list3 = (List) jsd.a(jscVar, jte.a);
                    lhgVarB.w(list3 != null ? (String) fcva.P(list3) : null);
                }
                jtn jtnVar6 = jte.y;
                String str = (String) jsd.a(jscVar, jtnVar6);
                if (str != null) {
                    jsl jslVarH2 = jslVar2;
                    while (true) {
                        if (jslVarH2 == null) {
                            break;
                        }
                        jsc jscVar2 = jslVarH2.c;
                        jsl jslVar4 = jslVarH2;
                        jtn jtnVar7 = jth.a;
                        if (!jscVar2.f(jtnVar7)) {
                            jslVarH2 = jslVar4.h();
                        } else if (((Boolean) jscVar2.b(jtnVar7)).booleanValue()) {
                            accessibilityNodeInfo.setViewIdResourceName(str);
                        }
                    }
                }
                if (((fctx) jsd.a(jscVar, jte.h)) != null) {
                    lhgVarB.C(true);
                }
                if (i != -1) {
                    int iB = jirVar.D.b(jslVar2.e);
                    if (iB != -1) {
                        accessibilityNodeInfo.setDrawingOrder(iB);
                    } else {
                        Log.w("AccessibilityDelegate", "Drawing order is not available, was AccessibilityNodeInfo requested for a child node before its parent?");
                    }
                }
                accessibilityNodeInfo.setPassword(jscVar.f(jte.J));
                accessibilityNodeInfo.setEditable(jscVar.f(jte.M));
                Integer num = (Integer) jsd.a(jscVar, jte.N);
                lhgVarB.G(num != null ? num.intValue() : -1);
                lhgVarB.y(jiv.d(jslVar2));
                jtn jtnVar8 = jte.k;
                lhgVarB.A(jscVar.f(jtnVar8));
                if (lhgVarB.aa()) {
                    lhgVarB.B(((Boolean) jscVar.b(jtnVar8)).booleanValue());
                    if (lhgVarB.ab()) {
                        lhgVarB.h(2);
                        jirVar.j = i;
                    } else {
                        lhgVarB.h(1);
                        lhgVarB.X(!jsp.a(jslVar2));
                        jrtVar = (jrt) jsd.a(jscVar, jte.j);
                        if (jrtVar != null) {
                            int i10 = jrtVar.a;
                            accessibilityNodeInfo.setLiveRegion((!jrt.a(i10, 0) && jrt.a(i10, 1)) ? 2 : 1);
                        }
                        lhgVarB.t(false);
                        jrnVar = (jrn) jsd.a(jscVar, jsa.b);
                        if (jrnVar == null) {
                            resources = resources2;
                            boolean zF3 = fdbq.f(jsd.a(jscVar, jtnVar5), true);
                            if (jrwVar == null) {
                                z = zF3;
                            } else {
                                z = zF3;
                                if (jrw.a(jrwVar.a, 4)) {
                                    boolean z2 = !z;
                                    lhgVarB.t(z2);
                                    if (jiv.d(jslVar2) && lhgVarB.Y()) {
                                        lhgVarB.i(new lhd(16, jrnVar.a));
                                    }
                                }
                            }
                            if (jrwVar != null && jrw.a(jrwVar.a, 3)) {
                            }
                        } else {
                            resources = resources2;
                        }
                        lhgVarB.F(false);
                        jrnVar2 = (jrn) jsd.a(jscVar, jsa.c);
                        if (jrnVar2 != null) {
                            lhgVarB.F(true);
                            if (jiv.d(jslVar2)) {
                                lhgVarB.i(new lhd(32, jrnVar2.a));
                            }
                        }
                        jrnVar3 = (jrn) jsd.a(jscVar, jsa.p);
                        if (jrnVar3 != null) {
                            lhgVarB.i(new lhd(16384, jrnVar3.a));
                        }
                        if (jiv.d(jslVar2)) {
                            jrn jrnVar5 = (jrn) jsd.a(jscVar, jsa.j);
                            if (jrnVar5 != null) {
                                lhgVarB.i(new lhd(2097152, jrnVar5.a));
                            }
                            jrn jrnVar6 = (jrn) jsd.a(jscVar, jsa.o);
                            if (jrnVar6 != null) {
                                lhgVarB.i(new lhd(android.R.id.accessibilityActionImeEnter, jrnVar6.a));
                            }
                            jrn jrnVar7 = (jrn) jsd.a(jscVar, jsa.q);
                            if (jrnVar7 != null) {
                                lhgVarB.i(new lhd(65536, jrnVar7.a));
                            }
                            jrn jrnVar8 = (jrn) jsd.a(jscVar, jsa.r);
                            if (jrnVar8 != null && lhgVarB.ab() && (primaryClipDescription = androidComposeView.y.a.getPrimaryClipDescription()) != null && primaryClipDescription.hasMimeType("text/*")) {
                                lhgVarB.i(new lhd(32768, jrnVar8.a));
                            }
                        }
                        strO = jir.O(jslVar2);
                        if (strO != null && strO.length() != 0) {
                            accessibilityNodeInfo.setTextSelection(jirVar.l(jslVar2), jirVar.k(jslVar2));
                            jrn jrnVar9 = (jrn) jsd.a(jscVar, jsa.i);
                            lhgVarB.i(new lhd(131072, jrnVar9 == null ? jrnVar9.a : null));
                            lhgVarB.h(256);
                            lhgVarB.h(512);
                            lhgVarB.H(11);
                            list = (List) jsd.a(jscVar, jte.a);
                            if ((list != null || list.isEmpty()) && jscVar.f(jsa.a) && ((!jscVar.f(jtnVar2) || fdbq.f(jsd.a(jscVar, jtnVar8), true)) && ((jcrVarA = jiv.a(jslVar2.b, jis.a)) == null || ((jscVarY = jcrVarA.y()) != null && fdbq.f(jsd.a(jscVarY, jtnVar8), true))))) {
                                lhgVarB.H(accessibilityNodeInfo.getMovementGranularities() | 20);
                            }
                        }
                        arrayList = new ArrayList();
                        arrayList.add("androidx.compose.ui.semantics.id");
                        charSequenceE = lhgVarB.e();
                        if (charSequenceE != null && charSequenceE.length() != 0 && jscVar.f(jsa.a)) {
                            arrayList.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                        }
                        if (jscVar.f(jtnVar6)) {
                            arrayList.add("androidx.compose.ui.semantics.testTag");
                        }
                        if (jscVar.f(jte.O)) {
                            arrayList.add("androidx.compose.ui.semantics.shapeType");
                            arrayList.add("androidx.compose.ui.semantics.shapeRect");
                            arrayList.add("androidx.compose.ui.semantics.shapeCorners");
                            arrayList.add("androidx.compose.ui.semantics.shapeRegion");
                        }
                        accessibilityNodeInfo.setAvailableExtraData(arrayList);
                        jrvVar = (jrv) jsd.a(jscVar, jte.c);
                        if (jrvVar != null) {
                            jtn jtnVar9 = jsa.h;
                            if (jscVar.f(jtnVar9)) {
                                lhgVarB.s("android.widget.SeekBar");
                            } else {
                                lhgVarB.s("android.widget.ProgressBar");
                            }
                            if (jrvVar != jrv.a) {
                                fddm fddmVar = jrvVar.c;
                                accessibilityNodeInfo.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, ((Number) fddmVar.c()).floatValue(), ((Number) fddmVar.b()).floatValue(), jrvVar.b));
                            }
                            if (jscVar.f(jtnVar9) && jiv.d(jslVar2)) {
                                float f = jrvVar.b;
                                fddm fddmVar2 = jrvVar.c;
                                if (f < fddu.c(((Number) fddmVar2.b()).floatValue(), ((Number) fddmVar2.c()).floatValue())) {
                                    lhgVarB.i(lhd.d);
                                }
                                if (f > fddu.d(((Number) fddmVar2.c()).floatValue(), ((Number) fddmVar2.b()).floatValue())) {
                                    lhgVarB.i(lhd.e);
                                }
                            }
                        }
                        if (jiv.d(jslVar2) && (jrnVar4 = (jrn) jsd.a(jscVar, jsa.h)) != null) {
                            lhgVarB.i(new lhd(android.R.id.accessibilityActionSetProgress, jrnVar4.a));
                        }
                        jsc jscVarF2 = jslVar2.f();
                        jtn jtnVar10 = jte.f;
                        jroVar = (jro) jsd.a(jscVarF2, jtnVar10);
                        if (jroVar == null) {
                            lhgVarB.u(lhe.a(jroVar.a, jroVar.b, 0));
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            if (jsd.a(jslVar2.f(), jte.e) != null) {
                                List listJ2 = jslVar2.j();
                                int size2 = listJ2.size();
                                for (int i11 = 0; i11 < size2; i11++) {
                                    jsl jslVar5 = (jsl) listJ2.get(i11);
                                    if (jslVar5.f().f(jtnVar5)) {
                                        arrayList2.add(jslVar5);
                                    }
                                }
                            }
                            if (!arrayList2.isEmpty()) {
                                boolean zA2 = jqa.a(arrayList2);
                                i2 = 0;
                                lhgVarB.u(lhe.a(zA2 ? 1 : arrayList2.size(), zA2 ? arrayList2.size() : 1, 0));
                            }
                            if (((jrp) jsd.a(jslVar2.f(), jte.g)) != null) {
                                throw null;
                            }
                            jsl jslVarH3 = jslVar2.h();
                            if (jslVarH3 != null && jsd.a(jslVarH3.f(), jte.e) != null && (((jroVar2 = (jro) jsd.a(jslVarH3.f(), jtnVar10)) == null || (jroVar2.a >= 0 && jroVar2.b >= 0)) && jslVar2.f().f(jtnVar5))) {
                                ArrayList arrayList3 = new ArrayList();
                                List listJ3 = jslVarH3.j();
                                int size3 = listJ3.size();
                                int i12 = i2;
                                int i13 = i12;
                                while (i12 < size3) {
                                    jsl jslVar6 = (jsl) listJ3.get(i12);
                                    if (jslVar6.f().f(jtnVar5)) {
                                        arrayList3.add(jslVar6);
                                        if (jslVar6.b.n() < jslVar2.b.n()) {
                                            i13++;
                                        }
                                    }
                                    i12++;
                                }
                                if (!arrayList3.isEmpty()) {
                                    boolean zA3 = jqa.a(arrayList3);
                                    int i14 = true != zA3 ? i13 : i2;
                                    if (true != zA3) {
                                        i13 = i2;
                                    }
                                    lhgVarB.v(lhf.a(i14, 1, i13, 1, ((Boolean) jslVar2.f().c(jtnVar5, jpz.a)).booleanValue()));
                                }
                            }
                            jry jryVar = (jry) jsd.a(jscVar, jte.t);
                            jrn jrnVar10 = (jrn) jsd.a(jscVar, jsa.d);
                            if (jryVar != null && jrnVar10 != null) {
                                if (!jqa.b(jslVar2)) {
                                    lhgVarB.s("android.widget.HorizontalScrollView");
                                }
                                if (((Number) jryVar.b.invoke()).floatValue() > 0.0f) {
                                    lhgVarB.O(true);
                                }
                                if (jiv.d(jslVar2)) {
                                    if (jir.I(jryVar)) {
                                        lhgVarB.i(lhd.d);
                                        lhgVarB.i(!jiv.f(jslVar2) ? lhd.m : lhd.k);
                                    }
                                    if (jir.H(jryVar)) {
                                        lhgVarB.i(lhd.e);
                                        lhgVarB.i(!jiv.f(jslVar2) ? lhd.k : lhd.m);
                                    }
                                }
                            }
                            jry jryVar2 = (jry) jsd.a(jscVar, jte.u);
                            if (jryVar2 != null && jrnVar10 != null) {
                                if (!jqa.b(jslVar2)) {
                                    lhgVarB.s("android.widget.ScrollView");
                                }
                                if (((Number) jryVar2.b.invoke()).floatValue() > 0.0f) {
                                    lhgVarB.O(true);
                                }
                                if (jiv.d(jslVar2)) {
                                    if (jir.I(jryVar2)) {
                                        lhgVarB.i(lhd.d);
                                        lhgVarB.i(lhd.l);
                                    }
                                    if (jir.H(jryVar2)) {
                                        lhgVarB.i(lhd.e);
                                        lhgVarB.i(lhd.j);
                                    }
                                }
                            }
                            if (Build.VERSION.SDK_INT >= 29) {
                                jrw jrwVar2 = (jrw) jsd.a(jscVar, jtnVar3);
                                if (jiv.d(jslVar2) && (jrwVar2 == null || !jrw.a(jrwVar2.a, 8))) {
                                    jrn jrnVar11 = (jrn) jsd.a(jscVar, jsa.x);
                                    if (jrnVar11 != null) {
                                        lhgVarB.i(new lhd(android.R.id.accessibilityActionPageUp, jrnVar11.a));
                                    }
                                    jrn jrnVar12 = (jrn) jsd.a(jscVar, jsa.z);
                                    if (jrnVar12 != null) {
                                        lhgVarB.i(new lhd(android.R.id.accessibilityActionPageDown, jrnVar12.a));
                                    }
                                    jrn jrnVar13 = (jrn) jsd.a(jscVar, jsa.y);
                                    if (jrnVar13 != null) {
                                        lhgVarB.i(new lhd(android.R.id.accessibilityActionPageLeft, jrnVar13.a));
                                    }
                                    jrn jrnVar14 = (jrn) jsd.a(jscVar, jsa.A);
                                    if (jrnVar14 != null) {
                                        lhgVarB.i(new lhd(android.R.id.accessibilityActionPageRight, jrnVar14.a));
                                    }
                                }
                            }
                            lhgVarB.J((CharSequence) jsd.a(jscVar, jte.d));
                            if (jiv.d(jslVar2)) {
                                jrn jrnVar15 = (jrn) jsd.a(jscVar, jsa.s);
                                if (jrnVar15 != null) {
                                    lhgVarB.i(new lhd(262144, jrnVar15.a));
                                }
                                jrn jrnVar16 = (jrn) jsd.a(jscVar, jsa.t);
                                if (jrnVar16 != null) {
                                    lhgVarB.i(new lhd(524288, jrnVar16.a));
                                }
                                jrn jrnVar17 = (jrn) jsd.a(jscVar, jsa.u);
                                if (jrnVar17 != null) {
                                    lhgVarB.i(new lhd(1048576, jrnVar17.a));
                                }
                                jtn jtnVar11 = jsa.w;
                                if (jscVar.f(jtnVar11)) {
                                    List list4 = (List) jscVar.b(jtnVar11);
                                    int size4 = list4.size();
                                    cth cthVar = jir.a;
                                    if (size4 >= cthVar.b) {
                                        throw new IllegalStateException("Can't have more than " + cthVar.b + " custom actions for one widget");
                                    }
                                    cvx cvxVar = new cvx(null);
                                    int i15 = cvf.a;
                                    cuq cuqVar2 = new cuq((byte[]) null);
                                    cvx cvxVar2 = jirVar.q;
                                    if (cvxVar2.a(i) >= 0) {
                                        cuq cuqVar3 = (cuq) cvy.a(cvxVar2, i);
                                        cug cugVar = new cug((byte[]) null);
                                        int[] iArr = cthVar.a;
                                        int i16 = cthVar.b;
                                        for (int i17 = i2; i17 < i16; i17++) {
                                            cugVar.f(iArr[i17]);
                                        }
                                        ArrayList arrayList4 = new ArrayList();
                                        int size5 = list4.size();
                                        int i18 = 0;
                                        while (i18 < size5) {
                                            jrr jrrVar = (jrr) list4.get(i18);
                                            cuqVar3.getClass();
                                            int i19 = size5;
                                            String str2 = jrrVar.a;
                                            if (cuqVar3.h(str2)) {
                                                int iF = cuqVar3.f(str2);
                                                cvxVar.f(iF, str2);
                                                cuqVar2.c(str2, iF);
                                                i3 = i18;
                                                int[] iArr2 = cugVar.a;
                                                int i20 = cugVar.b;
                                                cuqVar = cuqVar3;
                                                int i21 = 0;
                                                while (true) {
                                                    if (i21 >= i20) {
                                                        i21 = -1;
                                                        break;
                                                    }
                                                    int i22 = i20;
                                                    if (iF == iArr2[i21]) {
                                                        break;
                                                    }
                                                    i21++;
                                                    i20 = i22;
                                                }
                                                if (i21 >= 0) {
                                                    cugVar.c(i21);
                                                }
                                                lhgVarB.i(new lhd(iF, str2));
                                            } else {
                                                i3 = i18;
                                                cuqVar = cuqVar3;
                                                arrayList4.add(jrrVar);
                                            }
                                            i18 = i3 + 1;
                                            size5 = i19;
                                            cuqVar3 = cuqVar;
                                        }
                                        int size6 = arrayList4.size();
                                        for (int i23 = 0; i23 < size6; i23++) {
                                            jrr jrrVar2 = (jrr) arrayList4.get(i23);
                                            int iA = cugVar.a(i23);
                                            String str3 = jrrVar2.a;
                                            cvxVar.f(iA, str3);
                                            cuqVar2.c(str3, iA);
                                            lhgVarB.i(new lhd(iA, str3));
                                        }
                                    } else {
                                        int size7 = list4.size();
                                        for (int i24 = 0; i24 < size7; i24++) {
                                            jrr jrrVar3 = (jrr) list4.get(i24);
                                            int iA2 = cthVar.a(i24);
                                            String str4 = jrrVar3.a;
                                            cvxVar.f(iA2, str4);
                                            cuqVar2.c(str4, iA2);
                                            lhgVarB.i(new lhd(iA2, str4));
                                        }
                                    }
                                    jirVar.p.f(i, cvxVar);
                                    cvxVar2.f(i, cuqVar2);
                                }
                            }
                            lhgVarB.N(jiv.g(jslVar2, resources));
                            int iB2 = jirVar.w.b(i);
                            if (iB2 != -1) {
                                View viewA2 = joh.a(androidComposeView.F(), iB2);
                                if (viewA2 != null) {
                                    lhgVarB.V(viewA2);
                                } else {
                                    lhgVarB.W(androidComposeView, iB2);
                                }
                                bundle = null;
                                jirVar.t(i, lhgVarB, jirVar.y, null);
                            } else {
                                bundle = null;
                            }
                            int iB3 = jirVar.x.b(i);
                            if (iB3 != -1 && (viewA = joh.a(androidComposeView.F(), iB3)) != null) {
                                lhgVarB.U(viewA);
                                jirVar.t(i, lhgVarB, jirVar.z, bundle);
                            }
                            String str5 = (String) jsd.a(jscVar, jth.b);
                            if (str5 != null) {
                                lhgVarB.s(str5);
                            }
                            lhgVarR = lhgVarB;
                        }
                        i2 = 0;
                        if (((jrp) jsd.a(jslVar2.f(), jte.g)) != null) {
                        }
                    }
                }
                lhgVarB.X(!jsp.a(jslVar2));
                jrtVar = (jrt) jsd.a(jscVar, jte.j);
                if (jrtVar != null) {
                }
                lhgVarB.t(false);
                jrnVar = (jrn) jsd.a(jscVar, jsa.b);
                if (jrnVar == null) {
                }
                lhgVarB.F(false);
                jrnVar2 = (jrn) jsd.a(jscVar, jsa.c);
                if (jrnVar2 != null) {
                }
                jrnVar3 = (jrn) jsd.a(jscVar, jsa.p);
                if (jrnVar3 != null) {
                }
                if (jiv.d(jslVar2)) {
                }
                strO = jir.O(jslVar2);
                if (strO != null) {
                    accessibilityNodeInfo.setTextSelection(jirVar.l(jslVar2), jirVar.k(jslVar2));
                    jrn jrnVar92 = (jrn) jsd.a(jscVar, jsa.i);
                    lhgVarB.i(new lhd(131072, jrnVar92 == null ? jrnVar92.a : null));
                    lhgVarB.h(256);
                    lhgVarB.h(512);
                    lhgVarB.H(11);
                    list = (List) jsd.a(jscVar, jte.a);
                    if (list != null) {
                        lhgVarB.H(accessibilityNodeInfo.getMovementGranularities() | 20);
                    } else {
                        lhgVarB.H(accessibilityNodeInfo.getMovementGranularities() | 20);
                    }
                }
                arrayList = new ArrayList();
                arrayList.add("androidx.compose.ui.semantics.id");
                charSequenceE = lhgVarB.e();
                if (charSequenceE != null) {
                    arrayList.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                }
                if (jscVar.f(jtnVar6)) {
                }
                if (jscVar.f(jte.O)) {
                }
                accessibilityNodeInfo.setAvailableExtraData(arrayList);
                jrvVar = (jrv) jsd.a(jscVar, jte.c);
                if (jrvVar != null) {
                }
                if (jiv.d(jslVar2)) {
                    lhgVarB.i(new lhd(android.R.id.accessibilityActionSetProgress, jrnVar4.a));
                }
                jsc jscVarF22 = jslVar2.f();
                jtn jtnVar102 = jte.f;
                jroVar = (jro) jsd.a(jscVarF22, jtnVar102);
                if (jroVar == null) {
                }
                i2 = 0;
                if (((jrp) jsd.a(jslVar2.f(), jte.g)) != null) {
                }
            } else {
                lhgVarR = null;
            }
        }
        if (jirVar.m) {
            if (i == jirVar.i) {
                jirVar.k = lhgVarR;
            }
            if (i == jirVar.j) {
                jirVar.l = lhgVarR;
            }
        }
        return lhgVarR;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lhj
    public final lhg b(int i) {
        if (i != 1) {
            if (i == 2) {
                return a(this.a.i);
            }
            throw new IllegalArgumentException(a.g(i, "Unknown focus type: "));
        }
        int i2 = this.a.j;
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        return a(i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lhj
    public final void c(int i, lhg lhgVar, String str, Bundle bundle) {
        this.a.t(i, lhgVar, str, bundle);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Duplicate block (B:91:0x0185) to fix multi-entry loop: BACK_EDGE: B:91:0x0185 -> B:85:0x016f */
    /* JADX WARN: Code restructure failed: missing block: B:430:0x016f, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0610  */
    /* JADX WARN: Type inference failed for: r17v11 */
    /* JADX WARN: Type inference failed for: r17v12 */
    /* JADX WARN: Type inference failed for: r17v13 */
    /* JADX WARN: Type inference failed for: r17v14 */
    /* JADX WARN: Type inference failed for: r17v15 */
    /* JADX WARN: Type inference failed for: r17v16 */
    /* JADX WARN: Type inference failed for: r17v17 */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r17v6, types: [boolean] */
    @Override // defpackage.lhj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(int i, int i2, Bundle bundle) {
        jsl jslVar;
        ?? r17;
        int iL;
        boolean z;
        jgm jgmVar;
        int i3;
        boolean z2;
        float f;
        float fIntBitsToFloat;
        jrn jrnVar;
        jrn jrnVar2;
        CharSequence charSequence;
        List list;
        Bundle bundle2 = bundle;
        jir jirVar = this.a;
        jsn jsnVar = (jsn) jirVar.q().a(i);
        if (jsnVar == null || (jslVar = jsnVar.a) == null) {
            return false;
        }
        jsc jscVar = jslVar.c;
        boolean z3 = true;
        if (fdbq.f(jsd.a(jscVar, jte.n), true) && !jirVar.E()) {
            return false;
        }
        jgm jgmVar2 = null;
        f = null;
        Float f2 = null;
        jgmVar2 = null;
        jgmVar2 = null;
        jgmVar2 = null;
        BreakIterator breakIterator = null;
        BreakIterator breakIterator2 = null;
        if (i2 == 64) {
            if (!jirVar.F() || jirVar.C(i)) {
                return false;
            }
            int i4 = jirVar.i;
            if (i4 != Integer.MIN_VALUE) {
                jir.K(jirVar, i4, 65536, null, 12);
            }
            jirVar.i = i;
            jirVar.b.invalidate();
            jir.K(jirVar, i, 32768, null, 12);
            return true;
        }
        if (i2 == 128) {
            if (!jirVar.C(i)) {
                return false;
            }
            jirVar.i = Integer.MIN_VALUE;
            jirVar.k = null;
            jirVar.b.invalidate();
            jir.K(jirVar, i, 65536, null, 12);
            return true;
        }
        if (i2 == 256 || i2 == 512) {
            if (bundle2 == null) {
                return false;
            }
            boolean z4 = i2 == 256;
            int i5 = jslVar.e;
            int i6 = bundle2.getInt("ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT");
            boolean z5 = bundle2.getBoolean("ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN");
            Integer num = jirVar.s;
            if (num == null || i5 != num.intValue()) {
                jirVar.r = -1;
                jirVar.s = Integer.valueOf(i5);
            }
            String strO = jir.O(jslVar);
            if (strO == null || strO.length() == 0) {
                return false;
            }
            String strO2 = jir.O(jslVar);
            if (strO2 == null || strO2.length() == 0) {
                r17 = 0;
            } else {
                if (i6 == 1) {
                    z = false;
                    Locale locale = jirVar.b.getContext().getResources().getConfiguration().locale;
                    if (jgn.b == null) {
                        jgn.b = new jgn(locale);
                    }
                    jgn jgnVar = jgn.b;
                    jgnVar.getClass();
                    jgnVar.a = strO2;
                    BreakIterator breakIterator3 = jgnVar.c;
                    if (breakIterator3 == null) {
                        fdbq.c("impl");
                    } else {
                        breakIterator2 = breakIterator3;
                    }
                    breakIterator2.setText(strO2);
                    jgmVar = jgnVar;
                } else if (i6 == 2) {
                    z = false;
                    Locale locale2 = jirVar.b.getContext().getResources().getConfiguration().locale;
                    if (jgs.b == null) {
                        jgs.b = new jgs(locale2);
                    }
                    jgs jgsVar = jgs.b;
                    jgsVar.getClass();
                    jgsVar.a = strO2;
                    BreakIterator breakIterator4 = jgsVar.c;
                    if (breakIterator4 == null) {
                        fdbq.c("impl");
                    } else {
                        breakIterator = breakIterator4;
                    }
                    breakIterator.setText(strO2);
                    jgmVar = jgsVar;
                } else if (i6 == 4) {
                    r17 = false;
                    if (jscVar.f(jsa.a)) {
                        jyi jyiVarC = joh.c(jscVar);
                        r17 = false;
                        if (jyiVarC != null) {
                            if (i6 == 4) {
                                if (jgo.b == null) {
                                    jgo.b = new jgo();
                                }
                                jgo jgoVar = jgo.b;
                                jgoVar.getClass();
                                jgoVar.a = strO2;
                                jgoVar.c = jyiVarC;
                                jgmVar2 = jgoVar;
                                r17 = false;
                            } else {
                                if (jgp.b == null) {
                                    jgp.b = new jgp();
                                }
                                jgp jgpVar = jgp.b;
                                jgpVar.getClass();
                                jgpVar.a = strO2;
                                jgpVar.c = jyiVarC;
                                jgpVar.d = jslVar;
                                jgmVar2 = jgpVar;
                                r17 = false;
                            }
                        }
                    }
                } else if (i6 != 8) {
                    r17 = false;
                    if (i6 == 16) {
                    }
                } else {
                    if (jgq.b == null) {
                        jgq.b = new jgq();
                    }
                    jgm jgmVar3 = jgq.b;
                    jgmVar3.getClass();
                    jgmVar3.a = strO2;
                    jgmVar2 = jgmVar3;
                    r17 = false;
                }
                jgmVar2 = jgmVar;
                r17 = z;
            }
            if (jgmVar2 == null) {
                return r17;
            }
            int iK = jirVar.k(jslVar);
            if (iK == -1) {
                iK = z4 ? r17 : strO.length();
            }
            int[] iArrC = z4 ? jgmVar2.c(iK) : jgmVar2.d(iK);
            if (iArrC == null) {
                return r17;
            }
            int i7 = iArrC[r17];
            int i8 = iArrC[1];
            int i9 = true != z4 ? i7 : i8;
            if (z5 && !jscVar.f(jte.a) && jscVar.f(jte.E)) {
                iL = jirVar.l(jslVar);
                if (iL == -1) {
                    iL = true != z4 ? i8 : i7;
                }
            } else {
                iL = i9;
            }
            jirVar.u = new jik(jslVar, true != z4 ? 512 : 256, i6, i7, i8, SystemClock.uptimeMillis());
            jirVar.J(jslVar, iL, i9, true);
            return true;
        }
        if (i2 == 16384) {
            jrn jrnVar3 = (jrn) jsd.a(jscVar, jsa.p);
            if (jrnVar3 == null) {
                return false;
            }
            return ((Boolean) ((fdae) jrnVar3.b).invoke()).booleanValue();
        }
        if (i2 == 131072) {
            if (bundle2 != null) {
                i3 = bundle2.getInt("ACTION_ARGUMENT_SELECTION_START_INT", -1);
            } else {
                i3 = -1;
                bundle2 = null;
            }
            boolean zJ = jirVar.J(jslVar, i3, bundle2 != null ? bundle2.getInt("ACTION_ARGUMENT_SELECTION_END_INT", -1) : -1, false);
            if (zJ) {
                jir.K(jirVar, jirVar.m(jslVar.e), 0, null, 12);
            }
            return zJ;
        }
        if (!jiv.d(jslVar)) {
            return false;
        }
        if (i2 == 1) {
            AndroidComposeView androidComposeView = jirVar.b;
            if (androidComposeView.isInTouchMode()) {
                androidComposeView.requestFocusFromTouch();
            }
            jrn jrnVar4 = (jrn) jsd.a(jscVar, jsa.v);
            if (jrnVar4 == null) {
                return false;
            }
            return ((Boolean) ((fdae) jrnVar4.b).invoke()).booleanValue();
        }
        if (i2 == 2) {
            if (!fdbq.f(jsd.a(jscVar, jte.k), true)) {
                return false;
            }
            jirVar.b.i.g(false, true, 8);
            return true;
        }
        switch (i2) {
            case 16:
                jrn jrnVar5 = (jrn) jsd.a(jscVar, jsa.b);
                Boolean bool = jrnVar5 != null ? (Boolean) ((fdae) jrnVar5.b).invoke() : null;
                jir.K(jirVar, i, 1, null, 12);
                if (bool == null) {
                    return false;
                }
                return bool.booleanValue();
            case 32:
                jrn jrnVar6 = (jrn) jsd.a(jscVar, jsa.c);
                if (jrnVar6 == null) {
                    return false;
                }
                return ((Boolean) ((fdae) jrnVar6.b).invoke()).booleanValue();
            case 4096:
            case 8192:
                break;
            case 32768:
                jrn jrnVar7 = (jrn) jsd.a(jscVar, jsa.r);
                if (jrnVar7 == null) {
                    return false;
                }
                return ((Boolean) ((fdae) jrnVar7.b).invoke()).booleanValue();
            case 65536:
                jrn jrnVar8 = (jrn) jsd.a(jscVar, jsa.q);
                if (jrnVar8 == null) {
                    return false;
                }
                return ((Boolean) ((fdae) jrnVar8.b).invoke()).booleanValue();
            case 262144:
                jrn jrnVar9 = (jrn) jsd.a(jscVar, jsa.s);
                if (jrnVar9 == null) {
                    return false;
                }
                return ((Boolean) ((fdae) jrnVar9.b).invoke()).booleanValue();
            case 524288:
                jrn jrnVar10 = (jrn) jsd.a(jscVar, jsa.t);
                if (jrnVar10 == null) {
                    return false;
                }
                return ((Boolean) ((fdae) jrnVar10.b).invoke()).booleanValue();
            case 1048576:
                jrn jrnVar11 = (jrn) jsd.a(jscVar, jsa.u);
                if (jrnVar11 == null) {
                    return false;
                }
                return ((Boolean) ((fdae) jrnVar11.b).invoke()).booleanValue();
            case 2097152:
                String string = bundle2 != null ? bundle2.getString("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE") : null;
                jrn jrnVar12 = (jrn) jsd.a(jscVar, jsa.j);
                if (jrnVar12 == null) {
                    return false;
                }
                if (string == null) {
                    string = "";
                }
                return ((Boolean) ((fdap) jrnVar12.b).invoke(new juo(string))).booleanValue();
            case android.R.id.accessibilityActionShowOnScreen:
                jsl jslVarH = jslVar.h();
                if (jslVarH != null) {
                    jrnVar = (jrn) jsd.a(jslVarH.c, jsa.d);
                    while (jslVarH != null && jrnVar == null) {
                        jslVarH = jslVarH.h();
                        if (jslVarH != null) {
                            jrnVar = (jrn) jsd.a(jslVarH.c, jsa.d);
                        }
                    }
                    if (jslVarH == null) {
                        ihu ihuVarC = jslVar.c();
                        return jirVar.b.requestRectangleOnScreen(new Rect((int) Math.floor(ihuVarC.b), (int) Math.floor(ihuVarC.c), fdcu.b((float) Math.ceil(ihuVarC.d)), fdcu.b((float) Math.ceil(ihuVarC.e))));
                    }
                    jcr jcrVar = jslVarH.b;
                    ihu ihuVarD = ivz.d(jcrVar.w());
                    ivy ivyVarR = jcrVar.w().r();
                    ihu ihuVarF = ihuVarD.f(ivyVarR != null ? ivz.a(ivyVarR) : 0L);
                    ihu ihuVarA = ihv.a(jslVar.a(), kjh.d(jslVar.b()));
                    jsc jscVar2 = jslVarH.c;
                    jry jryVar = (jry) jsd.a(jscVar2, jte.t);
                    jry jryVar2 = (jry) jsd.a(jscVar2, jte.u);
                    float fJ = jir.j(ihuVarA.b - ihuVarF.b, ihuVarA.d - ihuVarF.d);
                    if (jryVar != null && jryVar.c) {
                        fJ = -fJ;
                    }
                    if (jiv.f(jslVar)) {
                        fJ = -fJ;
                    }
                    float fJ2 = jir.j(ihuVarA.c - ihuVarF.c, ihuVarA.e - ihuVarF.e);
                    if (jryVar2 != null && jryVar2.c) {
                        fJ2 = -fJ2;
                    }
                    return jrnVar != null && ((Boolean) ((fdat) jrnVar.b).a(Float.valueOf(fJ), Float.valueOf(fJ2))).booleanValue();
                }
                jrnVar = null;
                break;
            case android.R.id.accessibilityActionSetProgress:
                if (bundle2 == null || !bundle2.containsKey("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE") || (jrnVar2 = (jrn) jsd.a(jscVar, jsa.h)) == null) {
                    return false;
                }
                return ((Boolean) ((fdap) jrnVar2.b).invoke(Float.valueOf(bundle2.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")))).booleanValue();
            case android.R.id.accessibilityActionImeEnter:
                jrn jrnVar13 = (jrn) jsd.a(jscVar, jsa.o);
                if (jrnVar13 == null) {
                    return false;
                }
                return ((Boolean) ((fdae) jrnVar13.b).invoke()).booleanValue();
            default:
                switch (i2) {
                    case android.R.id.accessibilityActionScrollUp:
                    case android.R.id.accessibilityActionScrollLeft:
                    case android.R.id.accessibilityActionScrollDown:
                    case android.R.id.accessibilityActionScrollRight:
                        break;
                    default:
                        switch (i2) {
                            case android.R.id.accessibilityActionPageUp:
                                jrn jrnVar14 = (jrn) jsd.a(jscVar, jsa.x);
                                if (jrnVar14 != null) {
                                    break;
                                }
                                break;
                            case android.R.id.accessibilityActionPageDown:
                                jrn jrnVar15 = (jrn) jsd.a(jscVar, jsa.z);
                                if (jrnVar15 != null) {
                                    break;
                                }
                                break;
                            case android.R.id.accessibilityActionPageLeft:
                                jrn jrnVar16 = (jrn) jsd.a(jscVar, jsa.y);
                                if (jrnVar16 != null) {
                                    break;
                                }
                                break;
                            case android.R.id.accessibilityActionPageRight:
                                jrn jrnVar17 = (jrn) jsd.a(jscVar, jsa.A);
                                if (jrnVar17 != null) {
                                    break;
                                }
                                break;
                            default:
                                cvx cvxVar = (cvx) cvy.a(jirVar.p, i);
                                if (cvxVar != null && (charSequence = (CharSequence) cvy.a(cvxVar, i2)) != null && (list = (List) jsd.a(jscVar, jsa.w)) != null) {
                                    int size = list.size();
                                    for (int i10 = 0; i10 < size; i10++) {
                                        jrr jrrVar = (jrr) list.get(i10);
                                        if (fdbq.f(jrrVar.a, charSequence)) {
                                            break;
                                        }
                                    }
                                    break;
                                }
                                break;
                        }
                }
                return false;
        }
        boolean z6 = i2 == 4096;
        boolean z7 = i2 == 8192;
        boolean z8 = i2 == 16908345;
        boolean z9 = i2 == 16908347;
        boolean z10 = i2 == 16908344;
        boolean z11 = z8 || z9 || z6 || z7;
        if (!z10 && i2 != 16908346 && !z6 && !z7) {
            z3 = false;
        }
        if (z6 || z7) {
            jrv jrvVar = (jrv) jsd.a(jscVar, jte.c);
            jrn jrnVar18 = (jrn) jsd.a(jscVar, jsa.h);
            if (jrvVar != null && jrnVar18 != null) {
                fddm fddmVar = jrvVar.c;
                float fC = (fddu.c(((Number) fddmVar.b()).floatValue(), ((Number) fddmVar.c()).floatValue()) - fddu.d(((Number) fddmVar.c()).floatValue(), ((Number) fddmVar.b()).floatValue())) / 20.0f;
                if (z7) {
                    fC = -fC;
                }
                return ((Boolean) ((fdap) jrnVar18.b).invoke(Float.valueOf(jrvVar.b + fC))).booleanValue();
            }
        }
        long jB = ivz.d(jslVar.b.w()).b();
        ArrayList arrayList = new ArrayList();
        jrn jrnVar19 = (jrn) jsd.a(jscVar, jsa.B);
        if (jrnVar19 != null && ((Boolean) ((fdap) jrnVar19.b).invoke(arrayList)).booleanValue()) {
            f2 = (Float) arrayList.get(0);
        }
        jrn jrnVar20 = (jrn) jsd.a(jscVar, jsa.d);
        if (jrnVar20 == null) {
            return false;
        }
        jry jryVar3 = (jry) jsd.a(jscVar, jte.t);
        if (jryVar3 == null || !z11) {
            z2 = z3;
            f = 0.0f;
        } else {
            if (f2 != null) {
                fIntBitsToFloat = f2.floatValue();
                z2 = z3;
                f = 0.0f;
            } else {
                z2 = z3;
                f = 0.0f;
                fIntBitsToFloat = Float.intBitsToFloat((int) (jB >> 32));
            }
            if (z8 || z7) {
                fIntBitsToFloat = -fIntBitsToFloat;
            }
            if (jryVar3.c) {
                fIntBitsToFloat = -fIntBitsToFloat;
            }
            if (jiv.f(jslVar) && (z8 || z9)) {
                fIntBitsToFloat = -fIntBitsToFloat;
            }
            if (jir.G(jryVar3, fIntBitsToFloat)) {
                jtn jtnVar = jsa.y;
                if (!jscVar.f(jtnVar) && !jscVar.f(jsa.A)) {
                    return ((Boolean) ((fdat) jrnVar20.b).a(Float.valueOf(fIntBitsToFloat), Float.valueOf(f))).booleanValue();
                }
                jrn jrnVar21 = fIntBitsToFloat > f ? (jrn) jsd.a(jscVar, jsa.A) : (jrn) jsd.a(jscVar, jtnVar);
                if (jrnVar21 == null) {
                    return false;
                }
                return ((Boolean) ((fdae) jrnVar21.b).invoke()).booleanValue();
            }
        }
        jry jryVar4 = (jry) jsd.a(jscVar, jte.u);
        if (jryVar4 != null && z2) {
            float fFloatValue = f2 != null ? f2.floatValue() : Float.intBitsToFloat((int) (jB & 4294967295L));
            if (z10 || z7) {
                fFloatValue = -fFloatValue;
            }
            if (jryVar4.c) {
                fFloatValue = -fFloatValue;
            }
            if (jir.G(jryVar4, fFloatValue)) {
                jtn jtnVar2 = jsa.x;
                if (!jscVar.f(jtnVar2) && !jscVar.f(jsa.z)) {
                    return ((Boolean) ((fdat) jrnVar20.b).a(Float.valueOf(f), Float.valueOf(fFloatValue))).booleanValue();
                }
                jrn jrnVar22 = fFloatValue > f ? (jrn) jsd.a(jscVar, jsa.z) : (jrn) jsd.a(jscVar, jtnVar2);
                if (jrnVar22 == null) {
                    return false;
                }
                return ((Boolean) ((fdae) jrnVar22.b).invoke()).booleanValue();
            }
        }
        return false;
    }
}

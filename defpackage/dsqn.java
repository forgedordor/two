package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.apps.messaging.R;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dsqn extends ea implements dtki {
    private static final eksp ag = eksp.c("GnpSdk");
    public dsql a = null;
    private boolean ah;
    public dsqm b;
    public dsqs c;
    public boolean d;
    public dsom e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ea
    public final View M(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.M(layoutInflater, viewGroup, bundle);
        return layoutInflater.inflate(R.layout.gm_feature_highlight_fragment, viewGroup);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a() {
        fr frVar;
        if (G() == null || G().isFinishing() || !aF() || this.s || (frVar = this.B) == null) {
            return;
        }
        cg cgVar = new cg(frVar);
        cgVar.o(this);
        cgVar.k();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dtki
    public final dtkh b() {
        dsql dsqlVar = this.a;
        if (dsqlVar != null) {
            return dsqlVar.d;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ea
    public final void g(Context context) {
        super.g(context);
        try {
            ((drzh) ((fcsu) dxkg.a(context).fL().get(dsqn.class)).b()).a(this);
        } catch (Exception e) {
            ((eksl) ((eksl) ((eksl) ag.j()).g(e)).h("com/google/android/libraries/internal/growth/growthkit/internal/ui/impl/gm/taptarget/FeatureHighlightFragment", "onAttach", 'r', "FeatureHighlightFragment.java")).q("Failed to inject members.");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ea
    public final void h(Bundle bundle) {
        super.h(bundle);
        boolean z = false;
        if (bundle != null && bundle.getBoolean("showing")) {
            z = true;
        }
        this.ah = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ea
    public final void k(Bundle bundle) {
        bundle.putBoolean("showing", this.ah);
        this.d = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:146:0x025c A[Catch: dsph -> 0x04c9, TryCatch #1 {dsph -> 0x04c9, blocks: (B:26:0x0090, B:28:0x00b2, B:30:0x00b7, B:32:0x00bb, B:33:0x00bd, B:34:0x00c3, B:36:0x00c9, B:38:0x00cd, B:40:0x00d1, B:41:0x00d3, B:43:0x00db, B:44:0x00dd, B:45:0x00e5, B:47:0x00e9, B:48:0x00eb, B:49:0x00f1, B:51:0x00f7, B:53:0x00fb, B:54:0x00fd, B:55:0x0103, B:57:0x0109, B:59:0x010d, B:60:0x010f, B:61:0x0116, B:63:0x011c, B:65:0x0120, B:66:0x0122, B:67:0x0129, B:69:0x012f, B:71:0x0133, B:72:0x0135, B:118:0x0207, B:120:0x020d, B:122:0x0215, B:123:0x0217, B:125:0x021d, B:127:0x0222, B:126:0x0220, B:128:0x0224, B:130:0x022a, B:131:0x022e, B:133:0x0232, B:135:0x0236, B:136:0x0238, B:138:0x0242, B:139:0x0244, B:141:0x024a, B:143:0x0254, B:144:0x0256, B:146:0x025c, B:148:0x0266, B:150:0x026c, B:152:0x0270, B:153:0x0272, B:160:0x0287, B:162:0x0290, B:164:0x0294, B:165:0x0296, B:154:0x0277, B:156:0x027d, B:158:0x0281, B:159:0x0283, B:168:0x02a3, B:169:0x02c9, B:171:0x02d3, B:172:0x02d5, B:174:0x02d9, B:175:0x02db, B:177:0x02e6, B:178:0x02e8, B:180:0x02f5, B:182:0x02f9, B:183:0x02fb, B:184:0x0302, B:186:0x0308, B:188:0x030c, B:189:0x030e, B:190:0x0315, B:75:0x0141, B:77:0x0178, B:78:0x017c, B:80:0x0186, B:81:0x0188, B:83:0x018c, B:84:0x018e, B:86:0x0199, B:87:0x019b, B:89:0x01a6, B:90:0x01a8, B:92:0x01b4, B:94:0x01b8, B:95:0x01ba, B:96:0x01c0, B:98:0x01ca, B:99:0x01cc, B:101:0x01d2, B:103:0x01d6, B:104:0x01d8, B:106:0x01e0, B:107:0x01e2, B:112:0x01f6, B:114:0x01fb, B:116:0x01ff, B:117:0x0201, B:108:0x01ea, B:110:0x01ee, B:111:0x01f0), top: B:224:0x0090 }] */
    @Override // defpackage.ea
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l() {
        dsbi dsbiVar;
        dtkg dtkgVar;
        int i;
        boolean z;
        int iC;
        dsqn dsqnVar = this;
        super.l();
        Bundle bundle = dsqnVar.m;
        bundle.setClassLoader(dsbi.class.getClassLoader());
        dsbi dsbiVar2 = (dsbi) bundle.getParcelable("promo_context");
        etns etnsVar = etns.UNSPECIFIED;
        etns etnsVarB = etns.b(bundle.getInt("theme", etnsVar.d));
        dsqm dsqmVar = dsqnVar.b;
        dsbiVar2.getClass();
        dsom dsomVar = (dsom) dsqmVar.a.b();
        dsomVar.getClass();
        dsql dsqlVar = new dsql(dsbiVar2, dsomVar);
        dsqnVar.a = dsqlVar;
        dsqlVar.c = dsqnVar;
        dsqlVar.d = new dsqk(dsqlVar);
        if (dsqnVar.ah) {
            return;
        }
        etnj etnjVar = dsbiVar2.c().f;
        if (etnjVar == null) {
            etnjVar = etnj.a;
        }
        etnx etnxVar = etnjVar.c == 3 ? (etnx) etnjVar.d : etnx.a;
        int iA = etnd.a(etnjVar.h);
        boolean z2 = iA != 0 && iA == 3 && eehf.b();
        Context contextZ = dsqnVar.z();
        int iA2 = etnd.a(etnjVar.h);
        dsox dsoxVarA = dsoy.a(contextZ, etnsVarB, iA2 != 0 && iA2 == 3 && eehf.b());
        try {
            dtkgVar = new dtkg(dsqnVar.c.a(etnxVar));
            dtkgVar.u = dtkr.GoogleMaterial;
            dtkgVar.v = R.style.growthkit_feature_highlight;
            dtkgVar.s = true;
            dtkgVar.c = etnxVar.n;
            dtkgVar.e = etnxVar.o;
            if (etnsVarB == etnsVar) {
                if ((etnxVar.b & 1) != 0) {
                    eyax eyaxVar = etnxVar.e;
                    if (eyaxVar == null) {
                        eyaxVar = eyax.a;
                    }
                    dtkgVar.n = dxuy.c(eyaxVar);
                }
                int i2 = etnxVar.b;
                if ((i2 & 2) != 0) {
                    if ((i2 & 4) != 0) {
                        eyax eyaxVar2 = etnxVar.f;
                        if (eyaxVar2 == null) {
                            eyaxVar2 = eyax.a;
                        }
                        int iC2 = dxuy.c(eyaxVar2);
                        eyax eyaxVar3 = etnxVar.g;
                        if (eyaxVar3 == null) {
                            eyaxVar3 = eyax.a;
                        }
                        dtkgVar.b(iC2, dxuy.c(eyaxVar3));
                    } else {
                        eyax eyaxVar4 = etnxVar.f;
                        if (eyaxVar4 == null) {
                            eyaxVar4 = eyax.a;
                        }
                        dtkgVar.o = dxuy.c(eyaxVar4);
                    }
                }
                if ((etnxVar.b & 32) != 0) {
                    eyax eyaxVar5 = etnxVar.j;
                    if (eyaxVar5 == null) {
                        eyaxVar5 = eyax.a;
                    }
                    dtkgVar.b = dxuy.c(eyaxVar5);
                }
                if ((etnxVar.b & 16) != 0) {
                    eyax eyaxVar6 = etnxVar.i;
                    if (eyaxVar6 == null) {
                        eyaxVar6 = eyax.a;
                    }
                    dtkgVar.c(dxuy.c(eyaxVar6));
                }
                if ((etnxVar.b & 8) != 0) {
                    eyax eyaxVar7 = etnxVar.h;
                    if (eyaxVar7 == null) {
                        eyaxVar7 = eyax.a;
                    }
                    dtkgVar.g(dxuy.c(eyaxVar7));
                }
                if ((etnxVar.b & 64) != 0) {
                    eyax eyaxVar8 = etnxVar.k;
                    if (eyaxVar8 == null) {
                        eyaxVar8 = eyax.a;
                    }
                    dtkgVar.q = dxuy.c(eyaxVar8);
                }
            } else if (!z2 || dsoxVarA == null) {
                etkx etkxVar = dspi.c(etnsVarB, etnxVar.l).d;
                if (etkxVar == null) {
                    etkxVar = etkx.a;
                }
                eyax eyaxVar9 = etkxVar.c;
                if (eyaxVar9 == null) {
                    eyaxVar9 = eyax.a;
                }
                dtkgVar.g(dxuy.c(eyaxVar9));
                eyax eyaxVar10 = etkxVar.d;
                if (eyaxVar10 == null) {
                    eyaxVar10 = eyax.a;
                }
                dtkgVar.c(dxuy.c(eyaxVar10));
                eyax eyaxVar11 = etkxVar.e;
                if (eyaxVar11 == null) {
                    eyaxVar11 = eyax.a;
                }
                dtkgVar.n = dxuy.c(eyaxVar11);
                if ((etkxVar.b & 16) != 0) {
                    eyax eyaxVar12 = etkxVar.g;
                    if (eyaxVar12 == null) {
                        eyaxVar12 = eyax.a;
                    }
                    dtkgVar.q = dxuy.c(eyaxVar12);
                }
                etkx etkxVar2 = dspi.c(etnsVarB, etnxVar.m).d;
                if (etkxVar2 == null) {
                    etkxVar2 = etkx.a;
                }
                if ((etkxVar2.b & 4) != 0) {
                    eyax eyaxVar13 = etkxVar2.e;
                    if (eyaxVar13 == null) {
                        eyaxVar13 = eyax.a;
                    }
                    int iC3 = dxuy.c(eyaxVar13);
                    eyax eyaxVar14 = etkxVar2.f;
                    if (eyaxVar14 == null) {
                        eyaxVar14 = eyax.a;
                    }
                    dtkgVar.b(iC3, dxuy.c(eyaxVar14));
                } else {
                    eyax eyaxVar15 = etkxVar2.f;
                    if (eyaxVar15 == null) {
                        eyaxVar15 = eyax.a;
                    }
                    dtkgVar.o = dxuy.c(eyaxVar15);
                }
                if ((etkxVar2.b & 1) != 0) {
                    eyax eyaxVar16 = etkxVar2.c;
                    if (eyaxVar16 == null) {
                        eyaxVar16 = eyax.a;
                    }
                    dtkgVar.b = dxuy.c(eyaxVar16);
                }
            } else {
                int i3 = ((dsov) dsoxVarA).c;
                int i4 = ((dsov) dsoxVarA).a;
                int iA3 = dxuy.a(i3, i4, 25);
                int iA4 = dxuy.a(i3, i4, 18);
                dtkgVar.g(i4);
                dtkgVar.c(((dsov) dsoxVarA).f);
                dtkgVar.n = i3;
                dtkgVar.q = kzb.h(contextZ.getColor(R.color.feature_highlight_dynamic_scrim), 102);
                dtkgVar.b(iA3, iA4);
                if (etnxVar.s) {
                    dtkgVar.b = i4;
                }
            }
            if ((etnxVar.b & 4096) != 0) {
                etnw etnwVarB = etnw.b(etnxVar.q);
                if (etnwVarB == null) {
                    etnwVarB = etnw.PULSE_WITH_INNER_CIRCLE;
                }
                dtkgVar.t = etnwVarB.ordinal() != 1 ? dtln.PULSE_WITH_INNER_CIRCLE : dtln.PULSE;
            }
            i = etnxVar.b;
            if ((i & 8192) != 0) {
                dtkgVar.r = etnxVar.r;
            }
        } catch (dsph unused) {
            dsbiVar = dsbiVar2;
        }
        if ((i & 1024) != 0) {
            etlk etlkVar = etnxVar.p;
            if (etlkVar == null) {
                etlkVar = etlk.a;
            }
            etli etliVar = etli.ACTION_DISMISS;
            etli etliVarB = etli.b(etlkVar.e);
            if (etliVarB == null) {
                etliVarB = etli.ACTION_UNKNOWN;
            }
            if (!etliVar.equals(etliVarB)) {
                etli etliVar2 = etli.ACTION_ACKNOWLEDGE;
                etli etliVarB2 = etli.b(etlkVar.e);
                if (etliVarB2 == null) {
                    etliVarB2 = etli.ACTION_UNKNOWN;
                }
                if (etliVar2.equals(etliVarB2)) {
                    dtkgVar.g = etlkVar.f;
                    dtkgVar.k = 1;
                    dtkgVar.l = 0;
                    if (etnsVarB == etnsVar) {
                        if ((etlkVar.b & 4) != 0) {
                            eyax eyaxVar17 = etlkVar.g;
                            if (eyaxVar17 == null) {
                                eyaxVar17 = eyax.a;
                            }
                            iC = dxuy.c(eyaxVar17);
                        } else if ((etnxVar.b & 16) != 0) {
                            eyax eyaxVar18 = etnxVar.i;
                            if (eyaxVar18 == null) {
                                eyaxVar18 = eyax.a;
                            }
                            iC = dxuy.c(eyaxVar18);
                        }
                        dtkgVar.f(iC);
                        if ((etlkVar.b & 8) != 0) {
                            eyax eyaxVar19 = etlkVar.h;
                            if (eyaxVar19 == null) {
                                eyaxVar19 = eyax.a;
                            }
                            dtkgVar.d(dxuy.c(eyaxVar19));
                        }
                    } else if (!z2 || dsoxVarA == null) {
                        etkx etkxVar3 = dspi.c(etnsVarB, etlkVar.i).d;
                        if (etkxVar3 == null) {
                            etkxVar3 = etkx.a;
                        }
                        eyax eyaxVar20 = etkxVar3.c;
                        if (eyaxVar20 == null) {
                            eyaxVar20 = eyax.a;
                        }
                        dtkgVar.f(dxuy.c(eyaxVar20));
                        eyax eyaxVar21 = etkxVar3.f;
                        if (eyaxVar21 == null) {
                            eyaxVar21 = eyax.a;
                        }
                        dtkgVar.d(dxuy.c(eyaxVar21));
                        if ((etkxVar3.b & 32) != 0) {
                            eyax eyaxVar22 = etkxVar3.h;
                            if (eyaxVar22 == null) {
                                eyaxVar22 = eyax.a;
                            }
                            dtkgVar.e(dxuy.c(eyaxVar22));
                        }
                        if ((etkxVar3.b & 4) != 0) {
                            eyax eyaxVar23 = etkxVar3.e;
                            if (eyaxVar23 == null) {
                                eyaxVar23 = eyax.a;
                            }
                            dtkgVar.a(dxuy.c(eyaxVar23));
                        }
                    } else {
                        dtkgVar.f(((dsov) dsoxVarA).a);
                        int i5 = ((dsov) dsoxVarA).c;
                        int i6 = ((dsov) dsoxVarA).d;
                        dtkgVar.d(dxuy.a(i5, i6, 25));
                        dtkgVar.e(((dsov) dsoxVarA).g);
                        dtkgVar.a(i6);
                    }
                }
            }
            dsqnVar.a();
            dsqnVar.e.b(dsbiVar, dsoo.FAILED_THEME_NOT_FOUND);
            return;
        }
        dtlp dtlpVar = dtkgVar.a;
        int i7 = dtkgVar.b;
        CharSequence charSequence = dtkgVar.c;
        ColorStateList colorStateList = dtkgVar.d;
        CharSequence charSequence2 = dtkgVar.e;
        ColorStateList colorStateList2 = dtkgVar.f;
        CharSequence charSequence3 = dtkgVar.g;
        ColorStateList colorStateList3 = dtkgVar.h;
        ColorStateList colorStateList4 = dtkgVar.i;
        ColorStateList colorStateList5 = dtkgVar.j;
        int i8 = dtkgVar.k;
        int i9 = dtkgVar.l;
        ColorStateList colorStateList6 = dtkgVar.m;
        dsbiVar = dsbiVar2;
        try {
            int i10 = dtkgVar.n;
            int i11 = dtkgVar.o;
            int i12 = dtkgVar.p;
            int i13 = dtkgVar.q;
            float f = dtkgVar.r;
            boolean z3 = dtkgVar.s;
            dtln dtlnVar = dtkgVar.t;
            dtkr dtkrVar = dtkgVar.u;
            int i14 = dtkgVar.v;
            if (dsqnVar.aF()) {
                try {
                    if (dsqnVar.s) {
                        z = true;
                    } else {
                        Bundle bundle2 = new Bundle();
                        bundle2.putParcelable("fh_view_finder", dtlpVar);
                        bundle2.putInt("fh_target_view_tint_color", i7);
                        bundle2.putInt("fh_confining_view_id", android.R.id.content);
                        bundle2.putCharSequence("fh_header_text", charSequence);
                        bundle2.putInt("fh_header_text_size_res", 0);
                        bundle2.putInt("fh_header_text_appearance", 0);
                        bundle2.putParcelable("fh_header_text_color", colorStateList);
                        bundle2.putInt("fh_header_text_alignment", 0);
                        bundle2.putCharSequence("fh_body_text", charSequence2);
                        bundle2.putInt("fh_body_text_size_res", 0);
                        bundle2.putInt("fh_body_text_appearance", 0);
                        bundle2.putParcelable("fh_body_text_color", colorStateList2);
                        bundle2.putInt("fh_body_text_alignment", 0);
                        bundle2.putCharSequence("fh_dismiss_action_text", charSequence3);
                        bundle2.putInt("fh_dismiss_action_text_appearance", 0);
                        bundle2.putParcelable("fh_dismiss_action_text_color", colorStateList3);
                        bundle2.putParcelable("fh_dismiss_action_ripple_color", colorStateList4);
                        bundle2.putParcelable("fh_dismiss_action_stroke_color", colorStateList5);
                        bundle2.putInt("fh_dismiss_action_text_alignment", i8);
                        bundle2.putInt("fh_dismiss_action_button_alignment", i9);
                        bundle2.putParcelable("fh_dismiss_action_button_background_color", colorStateList6);
                        bundle2.putInt("fh_outer_color", i10);
                        bundle2.putInt("fh_pulse_inner_color", i11);
                        bundle2.putInt("fh_pulse_outer_color", i12);
                        bundle2.putInt("fh_scrim_color", i13);
                        bundle2.putInt("fh_target_text_color", 0);
                        bundle2.putInt("fh_target_drawable", 0);
                        bundle2.putInt("fh_target_drawable_color", 0);
                        bundle2.putBoolean("fh_target_shadow_enabled", z3);
                        bundle2.putFloat("fh_target_scale", f);
                        fr frVar = null;
                        bundle2.putString("fh_callback_id", null);
                        bundle2.putString("fh_task_tag", null);
                        bundle2.putInt("fh_vertical_offset_res", 0);
                        bundle2.putInt("fh_horizontal_offset_res", 0);
                        bundle2.putInt("fh_center_threshold_res", 0);
                        bundle2.putBoolean("fh_task_complete_on_tap", true);
                        bundle2.putLong("fh_duration", -1L);
                        bundle2.putBoolean("fh_pin_to_closest_vertical_edge", false);
                        bundle2.putBoolean("fh_swipe_to_dismiss_enabled", true);
                        bundle2.putBoolean("fh_tap_to_dismiss_enabled", true);
                        bundle2.putInt("fh_text_vertical_gravity_hint", 0);
                        bundle2.putCharSequence("fh_content_description", null);
                        bundle2.putSerializable("fh_pulse_animation_type", dtlnVar);
                        bundle2.putSerializable("fh_feature_highlight_style", dtkrVar);
                        bundle2.putInt("fh_theme_overlay", i14);
                        dtkq dtkqVar = new dtkq();
                        dtkqVar.at(bundle2);
                        eg egVarG = G();
                        fr frVarI = I();
                        if (!dtkqVar.aF()) {
                            dtkqVar.ai = 1;
                            cg cgVar = new cg(frVarI);
                            egVarG.getClass();
                            View viewFindViewById = egVarG.findViewById(R.id.featurehighlight_view);
                            dtkq dtkqVar2 = viewFindViewById instanceof dtli ? (dtkq) viewFindViewById.getTag(R.id.featurehighlight_view_tag_fragment) : null;
                            if (dtkqVar2 != null) {
                                frVar = dtkqVar2.B;
                            }
                            if (dtkqVar2 != null && frVar != null) {
                                if (frVar == frVarI) {
                                    cgVar.o(dtkqVar2);
                                } else {
                                    cg cgVar2 = new cg(frVar);
                                    cgVar2.o(dtkqVar2);
                                    cgVar2.j();
                                    frVar.al();
                                }
                            }
                            cgVar.u(dtkqVar, "com.google.android.libraries.material.featurehighlight.FeatureHighlightFragment");
                            cgVar.k();
                        }
                        z = true;
                        dsqnVar = this;
                    }
                } catch (dsph unused2) {
                    dsqnVar = this;
                }
            } else {
                z = true;
                dsqnVar = this;
            }
            dsqnVar.ah = z;
        } catch (dsph unused3) {
        }
    }
}

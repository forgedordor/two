package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.TypefaceSpan;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ScrollView;
import android.widget.TextView;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.blockandreportspam.ui.dialog.BlockAndReportSpamCallbacks;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class tlh {
    private static final ekgp d;
    public final eg a;
    public final fcsu b;
    public final fcsu c;
    private final fcsu e;
    private final fcsu f;
    private final fcsu g;
    private final eigp h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        ekgi ekgiVar = new ekgi();
        tlq tlqVar = tlq.BLOCK;
        Integer numValueOf = Integer.valueOf(R.string.block_dialog_title_2024_05_10);
        ekgiVar.i(tlqVar, numValueOf);
        ekgiVar.i(tlq.RBM_BLOCK, numValueOf);
        tlq tlqVar2 = tlq.SPAM;
        Integer numValueOf2 = Integer.valueOf(R.string.spam_dialog_title_2024_05_10);
        ekgiVar.i(tlqVar2, numValueOf2);
        ekgiVar.i(tlq.GROUP_SPAM, numValueOf2);
        d = ekgiVar.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public tlh(eg egVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, eigp eigpVar, fcsu fcsuVar5) {
        this.a = egVar;
        this.b = fcsuVar;
        this.e = fcsuVar2;
        this.f = fcsuVar3;
        this.g = fcsuVar4;
        this.h = eigpVar;
        this.c = fcsuVar5;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static IllegalArgumentException b(tlq tlqVar) {
        return new IllegalArgumentException(String.format("Unknown DialogType: %s", tlqVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static ParticipantsTable.BindData d(tlr tlrVar) {
        return ((tjl) ((tjt) tlrVar).f).a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final CharSequence a(tlr tlrVar) {
        String strO = d(tlrVar).O();
        if (TextUtils.isEmpty(strO)) {
            strO = this.a.getString(R.string.unknown_sender);
        }
        if (bbbe.d(d(tlrVar))) {
            return strO;
        }
        return ((cpga) this.g.b()).b(cssf.c(strO.replace(' ', (char) 160)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0295  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(final tlr tlrVar) {
        View view;
        TextView textView;
        CharSequence string;
        final CheckBox checkBox;
        TextView textView2;
        eg egVar = this.a;
        eeji eejiVar = new eeji(egVar);
        ekgp ekgpVar = d;
        tjt tjtVar = (tjt) tlrVar;
        tlq tlqVar = tjtVar.a;
        ejwl.a(ekgpVar.containsKey(tlqVar));
        tlq tlqVar2 = tlq.BLOCK;
        if (tlqVar == tlqVar2 || tlqVar == tlq.RBM_BLOCK) {
            Integer num = (Integer) ekgpVar.get(tlqVar);
            num.getClass();
            eejiVar.v(egVar.getString(num.intValue(), new Object[]{a(tlrVar)}));
        } else {
            Integer num2 = (Integer) ekgpVar.get(tlqVar);
            num2.getClass();
            eejiVar.u(num2.intValue());
        }
        int iOrdinal = tlqVar.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            View viewInflate = LayoutInflater.from(egVar).inflate(R.layout.block_dialog_view, (ViewGroup) egVar.getWindow().getDecorView().getRootView(), false);
            ScrollView scrollView = new ScrollView(egVar);
            scrollView.addView(viewInflate);
            eejiVar.w(scrollView);
            TextView textView3 = (TextView) viewInflate.findViewById(R.id.block_and_spam_dialog_body);
            if (tlqVar != tlqVar2) {
                CharSequence charSequenceA = a(tlrVar);
                if (bbbe.d(d(tlrVar))) {
                    String strA = cpef.a(egVar);
                    view = viewInflate;
                    textView = textView3;
                    string = dajs.b(egVar, this.e, this.f, egVar.getString(R.string.rbm_block_confirmation_message_spam_folder, new Object[]{charSequenceA, strA}), strA, null, tle.a);
                } else {
                    view = viewInflate;
                    textView = textView3;
                    string = new SpannableStringBuilder().append((CharSequence) egVar.getString(R.string.block_dialog_body_2024_05_10));
                }
            } else {
                view = viewInflate;
                textView = textView3;
                string = tlqVar == tlq.RBM_BLOCK ? egVar.getString(R.string.rbm_block_dialog_body) : dajs.c(egVar, this.e, this.f, R.string.spam_dialog_body_2024_05_10, tle.g, tle.f);
            }
            textView.setText(string);
            eebt.b(textView);
            eebt.c(textView);
            checkBox = (CheckBox) view.findViewById(R.id.block_and_spam_check_box);
            textView2 = (TextView) view.findViewById(R.id.block_and_spam_check_box_body);
            if (tlqVar == tlqVar2 && tlqVar != tlq.RBM_BLOCK) {
                ejwl.l(tlqVar == tlq.SPAM);
                textView2.setVisibility(8);
                if (d(tlrVar).X()) {
                    checkBox.setVisibility(8);
                } else {
                    checkBox.setVisibility(0);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(egVar.getString(R.string.spam_dialog_block_checkbox_title, new Object[]{a(tlrVar)}));
                    int length = spannableStringBuilder.length();
                    spannableStringBuilder.append((CharSequence) "\n");
                    spannableStringBuilder.setSpan(new AbsoluteSizeSpan(egVar.getResources().getDimensionPixelSize(R.dimen.block_and_spam_linebreak_text_size)), length, spannableStringBuilder.length(), 17);
                    int length2 = spannableStringBuilder.length();
                    spannableStringBuilder.append((CharSequence) egVar.getString(R.string.spam_dialog_block_checkbox_body));
                    AbsoluteSizeSpan absoluteSizeSpan = new AbsoluteSizeSpan(egVar.getResources().getDimensionPixelSize(R.dimen.block_and_spam_body_text_size));
                    TypefaceSpan typefaceSpan = new TypefaceSpan("sans-serif");
                    ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(eehg.d(egVar, R.attr.colorOnSurfaceVariant, "BlockAndReportSpamDialog"));
                    spannableStringBuilder.setSpan(absoluteSizeSpan, length2, spannableStringBuilder.length(), 17);
                    spannableStringBuilder.setSpan(typefaceSpan, length2, spannableStringBuilder.length(), 17);
                    spannableStringBuilder.setSpan(foregroundColorSpan, length2, spannableStringBuilder.length(), 17);
                    checkBox.setText(spannableStringBuilder);
                    checkBox.setChecked(((Boolean) tle.d.e()).booleanValue());
                    checkBox.setGravity(48);
                    view.findViewById(R.id.block_and_spam_check_box_container).setPadding(checkBox.getPaddingLeft(), egVar.getResources().getDimensionPixelSize(R.dimen.block_and_spam_check_box_container_conditional_top_padding), checkBox.getPaddingRight(), checkBox.getPaddingBottom());
                }
            } else if (d(tlrVar).aa() || !csdm.a(d(tlrVar).o()).e()) {
                checkBox.setVisibility(0);
                checkBox.setChecked(((Boolean) tle.e.e()).booleanValue());
                checkBox.setText(egVar.getString(R.string.report_spam_checkbox_title_2024_05_10));
                textView2.setVisibility(0);
                textView2.setText(tlqVar != tlq.RBM_BLOCK ? dajs.c(egVar, this.e, this.f, R.string.rbm_report_spam_checkbox_body, tle.c, tle.b) : dajs.c(egVar, this.e, this.f, R.string.report_spam_checkbox_body_2024_05_10, tle.c, tle.b));
                eebt.b(textView2);
                eebt.c(textView2);
            } else {
                checkBox.setVisibility(8);
                checkBox.setChecked(false);
                textView2.setVisibility(8);
            }
        } else if (iOrdinal != 2) {
            if (iOrdinal != 3) {
                throw b(tlqVar);
            }
            View viewInflate2 = LayoutInflater.from(egVar).inflate(R.layout.block_dialog_view, (ViewGroup) egVar.getWindow().getDecorView().getRootView(), false);
            ScrollView scrollView2 = new ScrollView(egVar);
            scrollView2.addView(viewInflate2);
            eejiVar.w(scrollView2);
            TextView textView32 = (TextView) viewInflate2.findViewById(R.id.block_and_spam_dialog_body);
            if (tlqVar != tlqVar2) {
            }
            textView.setText(string);
            eebt.b(textView);
            eebt.c(textView);
            checkBox = (CheckBox) view.findViewById(R.id.block_and_spam_check_box);
            textView2 = (TextView) view.findViewById(R.id.block_and_spam_check_box_body);
            if (tlqVar == tlqVar2) {
                if (d(tlrVar).aa()) {
                    checkBox.setVisibility(0);
                    checkBox.setChecked(((Boolean) tle.e.e()).booleanValue());
                    checkBox.setText(egVar.getString(R.string.report_spam_checkbox_title_2024_05_10));
                    textView2.setVisibility(0);
                    textView2.setText(tlqVar != tlq.RBM_BLOCK ? dajs.c(egVar, this.e, this.f, R.string.rbm_report_spam_checkbox_body, tle.c, tle.b) : dajs.c(egVar, this.e, this.f, R.string.report_spam_checkbox_body_2024_05_10, tle.c, tle.b));
                    eebt.b(textView2);
                    eebt.c(textView2);
                }
            }
        } else {
            String strA2 = cpef.a(egVar);
            SpannableStringBuilder spannableStringBuilderB = dajs.b(egVar, this.e, this.f, egVar.getString(R.string.report_group_spam_body_2024_05_10, new Object[]{strA2}), strA2, tle.c, tle.b);
            spannableStringBuilderB.setSpan(new AbsoluteSizeSpan(egVar.getResources().getDimensionPixelSize(R.dimen.block_and_spam_dialog_body_text_size)), 0, spannableStringBuilderB.length(), 17);
            eejiVar.l(spannableStringBuilderB);
            checkBox = null;
        }
        eejiVar.r(R.string.block_spam_dialog_positive_button_label, new eigf(this.h, "com/google/android/apps/messaging/blockandreportspam/ui/dialog/BlockAndReportSpamDialogs", "decorateButtons", 275, "BlockAndReportSpamDialogs#decorateButtons:positive", new DialogInterface.OnClickListener() { // from class: tlg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Removed duplicated region for block: B:18:0x0038  */
            /* JADX WARN: Removed duplicated region for block: B:36:0x0061  */
            /* JADX WARN: Removed duplicated region for block: B:52:0x00f5  */
            @Override // android.content.DialogInterface.OnClickListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void onClick(DialogInterface dialogInterface, int i) {
                boolean z;
                boolean z2;
                boolean z3;
                boolean z4;
                final int i2;
                tlr tlrVar2 = tlrVar;
                tlq tlqVar3 = tlq.BLOCK;
                tjt tjtVar2 = (tjt) tlrVar2;
                tlq tlqVar4 = tjtVar2.a;
                CheckBox checkBox2 = checkBox;
                if (tlqVar4 == tlqVar3 || tlqVar4 == tlq.RBM_BLOCK) {
                    z = true;
                } else {
                    if (tlqVar4 != tlq.GROUP_SPAM) {
                        ejwl.l(tlqVar4 == tlq.SPAM);
                        checkBox2.getClass();
                        if (checkBox2.getVisibility() != 0 || !checkBox2.isChecked()) {
                        }
                    }
                    z = false;
                }
                if (tlqVar4 == tlq.SPAM || tlqVar4 == tlq.GROUP_SPAM) {
                    z2 = true;
                } else {
                    ejwl.l(tlqVar4 == tlqVar3 || tlqVar4 == tlq.RBM_BLOCK);
                    checkBox2.getClass();
                    if (checkBox2.getVisibility() != 0 || !checkBox2.isChecked()) {
                        z2 = false;
                    }
                }
                tlh tlhVar = this.a;
                final BlockAndReportSpamCallbacks blockAndReportSpamCallbacks = (BlockAndReportSpamCallbacks) tlhVar.b.b();
                String string2 = tlhVar.a(tlrVar2).toString();
                if (z) {
                    z3 = z2;
                    z4 = true;
                } else if (z2) {
                    z4 = true;
                    z3 = true;
                } else {
                    z4 = false;
                    z3 = false;
                }
                ejwl.b(z4, "The dialog must result in at least the block or spam status being updated, if not both");
                tlp tlpVar = tjtVar2.f;
                ConversationIdType conversationIdType = tjtVar2.c;
                int i3 = tjtVar2.g;
                ParticipantsTable.BindData bindData = ((tjl) tlpVar).a;
                boolean z5 = z2;
                final tjp tjpVar = new tjp(bindData.R(), string2, conversationIdType.a(), i3, z, z3, Boolean.valueOf(bindData.X()), Boolean.valueOf(bindData.aa()), Integer.valueOf(bindData.o()), new tjr(bindData.R(), bindData.X(), bindData.aa(), bindData.o()));
                egpo egpoVar = new egpo(tjpVar);
                int iOrdinal2 = tlqVar4.ordinal();
                if (iOrdinal2 == 0) {
                    i2 = 3;
                } else if (iOrdinal2 == 1) {
                    i2 = 4;
                } else if (iOrdinal2 == 2) {
                    i2 = 5;
                } else if (iOrdinal2 != 3) {
                    i2 = 2;
                }
                if (tjtVar2.h == 2) {
                    final int i4 = tjtVar2.i;
                    final int i5 = tjtVar2.j;
                    auvh.h(eijx.h(new eooy() { // from class: tkw
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.eooy
                        public final ListenableFuture a() {
                            BlockAndReportSpamCallbacks blockAndReportSpamCallbacks2 = blockAndReportSpamCallbacks;
                            bakt baktVar = (bakt) blockAndReportSpamCallbacks2.g.b();
                            tld tldVar = tjpVar;
                            bvdk bvdkVarS = baktVar.s(barn.b(((tjg) tldVar).c));
                            if (bvdkVarS == null) {
                                bvdkVarS = bvdk.UNARCHIVED;
                            }
                            int i6 = i2;
                            eiju eijuVarA = blockAndReportSpamCallbacks2.a(tldVar, i4, i5, i6);
                            final int i7 = bvdkVarS.h;
                            return eijuVarA.h(new ejvr() { // from class: tkz
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejvr
                                public final Object apply(Object obj) {
                                    return Integer.valueOf(i7);
                                }
                            }, eoqg.a);
                        }
                    }, blockAndReportSpamCallbacks.h));
                    fcsu fcsuVar = blockAndReportSpamCallbacks.a;
                    if (!((eg) fcsuVar.b()).isFinishing()) {
                        ((dakl) blockAndReportSpamCallbacks.e.b()).j(((tix) blockAndReportSpamCallbacks.c.b()).a(tjpVar.b, tjpVar.e ? Optional.of(true) : Optional.empty(), tjpVar.f ? Optional.of(true) : Optional.empty(), false));
                        ((avmp) blockAndReportSpamCallbacks.d.b()).k((Context) fcsuVar.b());
                        ((eg) fcsuVar.b()).finish();
                    }
                } else {
                    ((egpr) blockAndReportSpamCallbacks.f.b()).h(egpq.a(blockAndReportSpamCallbacks.a(tjpVar, tjtVar2.i, tjtVar2.j, i2)), egpoVar, blockAndReportSpamCallbacks.i);
                }
                tjtVar2.b.run();
                int iOrdinal3 = tlqVar4.ordinal();
                if (iOrdinal3 == 0 || iOrdinal3 == 1 || iOrdinal3 == 2) {
                    return;
                }
                if (iOrdinal3 != 3) {
                    throw tlh.b(tlqVar4);
                }
                ParticipantsTable.BindData bindData2 = tjtVar2.d;
                bindData2.getClass();
                String strV = bindData2.V();
                strV.getClass();
                enep enepVar = (enep) eneq.a.createBuilder();
                tjtVar2.e.c();
                enepVar.copyOnWrite();
                eneq eneqVar = (eneq) enepVar.instance;
                eneqVar.e = 3;
                eneqVar.b = 4 | eneqVar.b;
                if (((Boolean) asqt.a.e()).booleanValue()) {
                    enepVar.copyOnWrite();
                    eneq eneqVar2 = (eneq) enepVar.instance;
                    eneqVar2.b |= 2;
                    eneqVar2.d = strV;
                }
                if (z5) {
                    enepVar.copyOnWrite();
                    eneq eneqVar3 = (eneq) enepVar.instance;
                    eneqVar3.c = 2;
                    eneqVar3.b |= 1;
                } else {
                    if (!z) {
                        return;
                    }
                    enepVar.copyOnWrite();
                    eneq eneqVar4 = (eneq) enepVar.instance;
                    eneqVar4.c = 1;
                    eneqVar4.b |= 1;
                }
                aspz aspzVar = (aspz) tlhVar.c.b();
                eneq eneqVar5 = (eneq) enepVar.build();
                enfb enfbVar = (enfb) enfc.a.createBuilder();
                enfbVar.copyOnWrite();
                enfc enfcVar = (enfc) enfbVar.instance;
                eneqVar5.getClass();
                enfcVar.d = eneqVar5;
                enfcVar.c = 10;
                aspzVar.f((enfc) enfbVar.build());
            }
        }));
        eejiVar.m(android.R.string.cancel, null);
        final iv ivVarCreate = eejiVar.create();
        if (tlqVar == tlq.GROUP_SPAM) {
            ivVarCreate.setOnShowListener(new DialogInterface.OnShowListener() { // from class: tlf
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) throws Resources.NotFoundException {
                    TextView textView4 = (TextView) ivVarCreate.findViewById(android.R.id.message);
                    textView4.getClass();
                    eebt.b(textView4);
                    eebt.c(textView4);
                    TypedValue typedValue = new TypedValue();
                    this.a.a.getResources().getValue(R.dimen.H1_spacing_multiplier, typedValue, true);
                    textView4.setLineSpacing(0.0f, typedValue.getFloat());
                }
            });
        }
        ivVarCreate.show();
        if (tlqVar == tlq.RBM_BLOCK) {
            aspz aspzVar = (aspz) this.c.b();
            enel enelVar = (enel) enem.a.createBuilder();
            tjtVar.e.c();
            enelVar.copyOnWrite();
            enem enemVar = (enem) enelVar.instance;
            enemVar.c = 3;
            enemVar.b |= 1;
            enem enemVar2 = (enem) enelVar.build();
            enfb enfbVar = (enfb) enfc.a.createBuilder();
            enfbVar.copyOnWrite();
            enfc enfcVar = (enfc) enfbVar.instance;
            enemVar2.getClass();
            enfcVar.d = enemVar2;
            enfcVar.c = 11;
            aspzVar.f((enfc) enfbVar.build());
        }
    }
}

package defpackage;

import android.content.Context;
import android.net.Uri;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.Pair;
import com.google.android.apps.messaging.R;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Comparator;
import j$.util.Optional;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class zgh {
    private static final ekrg o = ekrg.c("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/text/TextBubbleUiAdapter");
    private final ardm A;
    private final aafq B;
    public final Context a;
    public final afzc b;
    public final zqm c;
    public final ctfq d;
    public final fdjx e;
    public final fcyh f;
    public final fcyh g;
    public final arhm h;
    public final Optional i;
    public final Optional j;
    public final ConcurrentHashMap k;
    public final fdap l;
    public final fdap m;
    public final fdat n;
    private final cqmb p;
    private final cwmr q;
    private final cdrx r;
    private final zez s;
    private final cmvy t;
    private final apql u;
    private final cult v;
    private final aqkc w;
    private final aqkj x;
    private final aqkb y;
    private final fcsu z;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public zgh(Context context, cqmb cqmbVar, cwmr cwmrVar, cdrx cdrxVar, aafq aafqVar, afzc afzcVar, zez zezVar, zqm zqmVar, cmvy cmvyVar, apql apqlVar, ctfq ctfqVar, fdjx fdjxVar, fcyh fcyhVar, fcyh fcyhVar2, cult cultVar, arhm arhmVar, aqkc aqkcVar, aqkj aqkjVar, aqkb aqkbVar, fcsu fcsuVar, ardm ardmVar, Optional optional, Optional optional2) {
        context.getClass();
        cqmbVar.getClass();
        cwmrVar.getClass();
        afzcVar.getClass();
        zqmVar.getClass();
        cmvyVar.getClass();
        apqlVar.getClass();
        ctfqVar.getClass();
        fdjxVar.getClass();
        fcyhVar.getClass();
        fcyhVar2.getClass();
        cultVar.getClass();
        ardmVar.getClass();
        this.a = context;
        this.p = cqmbVar;
        this.q = cwmrVar;
        this.r = cdrxVar;
        this.B = aafqVar;
        this.b = afzcVar;
        this.s = zezVar;
        this.c = zqmVar;
        this.t = cmvyVar;
        this.u = apqlVar;
        this.d = ctfqVar;
        this.e = fdjxVar;
        this.f = fcyhVar;
        this.g = fcyhVar2;
        this.v = cultVar;
        this.h = arhmVar;
        this.w = aqkcVar;
        this.x = aqkjVar;
        this.y = aqkbVar;
        this.z = fcsuVar;
        this.A = ardmVar;
        this.i = optional;
        this.j = optional2;
        this.k = new ConcurrentHashMap();
        this.l = auxh.a(new zgc(this), 1000L, fdjxVar);
        this.m = auxh.a(new zgd(this), 1000L, fdjxVar);
        this.n = auxh.d(new zgf(this), fdjxVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final List e(List list) {
        zgg zggVar = new zgg();
        final fdat fdatVar = new fdat() { // from class: zfh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdat
            public final Object a(Object obj, Object obj2) {
                dijs dijsVar;
                dijs dijsVar2;
                diip diipVar = (diip) obj;
                boolean z = diipVar instanceof diin;
                diip diipVar2 = (diip) obj2;
                int i = 0;
                if (z && ((diin) diipVar).a == dijs.q) {
                    if ((diipVar2 instanceof diim) || ((diipVar2 instanceof diin) && ((dijsVar2 = ((diin) diipVar2).a) == dijs.p || dijsVar2 == dijs.n || dijsVar2 == dijs.o))) {
                        i = 1;
                    }
                } else if ((diipVar2 instanceof diin) && ((diin) diipVar2).a == dijs.q && ((diipVar instanceof diim) || (z && ((dijsVar = ((diin) diipVar).a) == dijs.p || dijsVar == dijs.n || dijsVar == dijs.o)))) {
                    i = -1;
                }
                return Integer.valueOf(i);
            }
        };
        Comparator comparatorThenComparing = Comparator.EL.thenComparing(zggVar, new java.util.Comparator() { // from class: zfi
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((Number) fdatVar.a(obj, obj2)).intValue();
            }
        });
        final fdat fdatVar2 = new fdat() { // from class: zfj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdat
            public final Object a(Object obj, Object obj2) {
                diip diipVar = (diip) obj;
                diip diipVar2 = (diip) obj2;
                return Integer.valueOf(diipVar.a() <= diipVar2.b() ? -1 : diipVar2.a() <= diipVar.b() ? 1 : fdbq.a(diipVar2.a(), diipVar.a()));
            }
        };
        java.util.Comparator comparatorThenComparing2 = Comparator.EL.thenComparing(comparatorThenComparing, new java.util.Comparator() { // from class: zfk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((Number) fdatVar2.a(obj, obj2)).intValue();
            }
        });
        comparatorThenComparing2.getClass();
        return fcva.al(list, comparatorThenComparing2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final String f(zfd zfdVar) {
        StringBuilder sb = new StringBuilder();
        amwf amwfVar = zfdVar.a;
        if (zgi.b(amwfVar)) {
            sb.append(this.a.getResources().getString(R.string.urgent_indicator));
            sb.append("\n");
        }
        cmvy cmvyVar = this.t;
        Context context = this.a;
        String strC = cmvyVar.c(context.getResources(), zgi.a(amwfVar));
        boolean zIsEmpty = TextUtils.isEmpty(amwfVar.c());
        if (!TextUtils.isEmpty(strC)) {
            sb.append(context.getResources().getString(R.string.conversation_message_view_subject_text));
            sb.append(strC);
            if (!zIsEmpty) {
                sb.append("\n");
                sb.append(amwfVar.c());
            }
        } else if (!zIsEmpty) {
            sb.append(amwfVar.c());
        }
        String string = sb.toString();
        if (TextUtils.isEmpty(string)) {
            ekrd ekrdVar = (ekrd) o.i();
            ekrdVar.X(cqnc.c, zfdVar.s);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/text/TextBubbleUiAdapter", "generateFullMessage", 322, "TextBubbleUiAdapter.kt")).w("Detected an empty text message. Message length=%s, subject length=%s", amwfVar.c().length(), strC != null ? Integer.valueOf(strC.length()) : null);
        }
        return string;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean g(String str) {
        cqmb cqmbVar = this.p;
        return cqmbVar.f() && str != null && str.length() != 0 && cqmbVar.g(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0133  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final auyl a(final fdjx fdjxVar, final zfd zfdVar) {
        auyl auxqVar;
        auyl auxqVar2;
        fdci fdciVar;
        int i;
        Object obj;
        auyl auylVarA;
        final ajmb ajmbVar = zfdVar.n;
        if (ajmbVar != null) {
            bvdk bvdkVar = zfdVar.r;
            if (bvdkVar == bvdk.BLOCKED_FOLDER) {
                ((ekrd) zez.a.f().h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/text/LinkPreviewUiAdapter", "hasLinkPreview", 290, "LinkPreviewUiAdapter.kt")).q("Blocked folder, skipping link preview");
            } else if (bvdkVar.f()) {
                ((ekrd) zez.a.f().h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/text/LinkPreviewUiAdapter", "hasLinkPreview", 295, "LinkPreviewUiAdapter.kt")).q("Spam folder, skipping link preview");
            } else if (bvdkVar == bvdk.CROSS_COUNTRY_FOLDER) {
                ((ekrd) zez.a.f().h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/text/LinkPreviewUiAdapter", "hasLinkPreview", 300, "LinkPreviewUiAdapter.kt")).q("Cross-country folder, skipping link preview");
            } else if (ajmbVar.j()) {
                ((ekrd) zez.a.f().h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/text/LinkPreviewUiAdapter", "hasLinkPreview", 305, "LinkPreviewUiAdapter.kt")).q("Link preview prevented");
            } else if (zfdVar.i) {
                ((ekrd) zez.a.f().h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/text/LinkPreviewUiAdapter", "hasLinkPreview", 310, "LinkPreviewUiAdapter.kt")).q("Spam recipient, skipping link preview");
            } else {
                final zez zezVar = this.s;
                if (zezVar.d.b() && zfdVar.k && !zfdVar.l) {
                    ((ekrd) zez.a.f().h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/text/LinkPreviewUiAdapter", "hasLinkPreview", 316, "LinkPreviewUiAdapter.kt")).q("Recipient is business and is not verified");
                } else {
                    boolean z = zezVar.l;
                    if (!zezVar.m) {
                        ((ekrd) zez.a.j().h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/text/LinkPreviewUiAdapter", "hasLinkPreview", 323, "LinkPreviewUiAdapter.kt")).q("Attempted to display link preview without preference loaded yet");
                    }
                    if (z) {
                        if (((Boolean) ((cczi) yjj.a.get()).e()).booleanValue()) {
                            String strC = ajmbVar.c();
                            final String strA = csss.a(strC);
                            if (strC != null && strA != null) {
                                ((ekrd) zez.a.f().h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/text/LinkPreviewUiAdapter", "createUiDataFlow", 112, "LinkPreviewUiAdapter.kt")).q("Youtube preview is loaded");
                                auxqVar = new auxq(new fdae() { // from class: zew
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdae
                                    public final Object invoke() {
                                        ajmb ajmbVar2 = ajmbVar;
                                        String strF = ajmbVar2.f();
                                        strF.getClass();
                                        String strD = ajmbVar2.d();
                                        strD.getClass();
                                        String strE = ajmbVar2.e();
                                        strE.getClass();
                                        String strD2 = ajmbVar2.d();
                                        strD2.getClass();
                                        return new zgm(strF, strD, strE, strA, strD2, new fdae() { // from class: zgl
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.fdae
                                            public final Object invoke() {
                                                return false;
                                            }
                                        });
                                    }
                                });
                            } else if (!zezVar.k.a() || !ajmbVar.g()) {
                                afhk afhkVar = zezVar.c;
                                if (!afhkVar.b() || ajmbVar.h()) {
                                    if (afhkVar.b()) {
                                        ((ekrd) zez.a.f().h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/text/LinkPreviewUiAdapter", "createTapToLoadUiDataFlow", 154, "LinkPreviewUiAdapter.kt")).q("Tombstone has not been seen yet");
                                    } else {
                                        ((ekrd) zez.a.f().h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/text/LinkPreviewUiAdapter", "createTapToLoadUiDataFlow", 156, "LinkPreviewUiAdapter.kt")).q("Preview is expired");
                                    }
                                    final fdci fdciVar2 = new fdci();
                                    fdciVar2.a = fdvf.a(new djvl(new fdae() { // from class: zep
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdae
                                        public final Object invoke() {
                                            Object objC;
                                            boolean z2;
                                            zez zezVar2 = zezVar;
                                            if (zezVar2.e.e()) {
                                                ((ekrd) zez.a.f().h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/text/LinkPreviewUiAdapter", "createTapToLoadUiDataFlow$lambda$5", 165, "LinkPreviewUiAdapter.kt")).q("Tap to load clicked; but user is selecting messages");
                                                z2 = false;
                                            } else {
                                                afhk afhkVar2 = zezVar2.c;
                                                if (!afhkVar2.b()) {
                                                    ((ekrd) zez.a.f().h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/text/LinkPreviewUiAdapter", "createTapToLoadUiDataFlow$lambda$5", 170, "LinkPreviewUiAdapter.kt")).q("Tap to load clicked; updating tombstone seen pref");
                                                    afhkVar2.h();
                                                }
                                                fdci fdciVar3 = fdciVar2;
                                                ((ekrd) zez.a.f().h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/text/LinkPreviewUiAdapter", "createTapToLoadUiDataFlow$lambda$5", 174, "LinkPreviewUiAdapter.kt")).q("Tap to load clicked; rendering spinner");
                                                Object obj2 = fdciVar3.a;
                                                obj2.getClass();
                                                fduf fdufVar = (fduf) obj2;
                                                do {
                                                    objC = fdufVar.c();
                                                } while (!fdufVar.g(objC, new djvj(null)));
                                                zfdVar.o.invoke();
                                                z2 = true;
                                            }
                                            return Boolean.valueOf(z2);
                                        }
                                    }));
                                    auxqVar = auyp.a((fdvc) fdciVar2.a);
                                } else if (ajmbVar.i()) {
                                    ((ekrd) zez.a.j().h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/text/LinkPreviewUiAdapter", "createUiDataFlow", 125, "LinkPreviewUiAdapter.kt")).q("Preview has failed");
                                    auxqVar = new auxq(new fdae() { // from class: zer
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdae
                                        public final Object invoke() {
                                            return new djve(null);
                                        }
                                    });
                                } else {
                                    final Uri uriA = ajmbVar.a();
                                    if (uriA != null) {
                                        ((ekrd) zez.a.j().h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/text/LinkPreviewUiAdapter", "createUiDataFlow", 131, "LinkPreviewUiAdapter.kt")).q("Preview is loaded");
                                        auxqVar2 = new auxq(new fdae() { // from class: zev
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.fdae
                                            public final Object invoke() {
                                                ajmb ajmbVar2 = ajmbVar;
                                                final Uri uriB = ajmbVar2.b();
                                                uriB.getClass();
                                                String strF = ajmbVar2.f();
                                                strF.getClass();
                                                String strA2 = zez.a(strF);
                                                String strD = ajmbVar2.d();
                                                strD.getClass();
                                                String strA3 = zez.a(strD);
                                                String strE = ajmbVar2.e();
                                                strE.getClass();
                                                String strD2 = ajmbVar2.d();
                                                strD2.getClass();
                                                final zez zezVar2 = zezVar;
                                                final zfd zfdVar2 = zfdVar;
                                                return new djvh(strA2, strA3, strE, uriA, strD2, zezVar2.i, new djvg(zfdVar2.e, zezVar2.j.a()), new fdae() { // from class: zet
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // defpackage.fdae
                                                    public final Object invoke() {
                                                        boolean z2;
                                                        final zez zezVar3 = zezVar2;
                                                        if (zezVar3.e.e()) {
                                                            ((ekrd) zez.a.f().h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/text/LinkPreviewUiAdapter", "createLoadedUiDataFlow$lambda$7$lambda$6", 207, "LinkPreviewUiAdapter.kt")).q("Preview clicked; but user is selecting messages");
                                                            z2 = false;
                                                        } else {
                                                            final Uri uri = uriB;
                                                            zfd zfdVar3 = zfdVar2;
                                                            ctfq ctfqVar = zezVar3.g;
                                                            fdae fdaeVar = new fdae() { // from class: zeu
                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // defpackage.fdae
                                                                public final Object invoke() {
                                                                    zezVar3.n.invoke(uri);
                                                                    return fctx.a;
                                                                }
                                                            };
                                                            String string = uri.toString();
                                                            string.getClass();
                                                            ctfqVar.a(new ctfs(fdaeVar, zfdVar3.s, string, !zfdVar3.c, zfdVar3.h, zfdVar3.k, zfdVar3.i, zfdVar3.j, zfdVar3.r.f()));
                                                            z2 = true;
                                                        }
                                                        return Boolean.valueOf(z2);
                                                    }
                                                });
                                            }
                                        });
                                    } else {
                                        ((ekrd) zez.a.j().h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/text/LinkPreviewUiAdapter", "createUiDataFlow", 134, "LinkPreviewUiAdapter.kt")).q("Preview has no link image url");
                                        auxqVar = new auxq(new fdae() { // from class: zes
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.fdae
                                            public final Object invoke() {
                                                return null;
                                            }
                                        });
                                    }
                                }
                            }
                        }
                    }
                    auxqVar2 = auxqVar;
                }
            }
            auxqVar = new auxq(new fdae() { // from class: zeq
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    return null;
                }
            });
            auxqVar2 = auxqVar;
        } else {
            auxqVar = new auxq(new fdae() { // from class: zeq
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    return null;
                }
            });
            auxqVar2 = auxqVar;
        }
        auyl auylVarA2 = g(f(zfdVar)) ? auyp.a(this.v.a) : new auxq(new fdae() { // from class: zfg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return true;
            }
        });
        final String strF = f(zfdVar);
        final zeo zeoVar = (zeo) this.k.get(zfdVar.s.a());
        if (zeoVar != null) {
            auylVarA = new auxq(new fdae() { // from class: zfq
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    zgh zghVar = this.a;
                    zfd zfdVar2 = zfdVar;
                    zeo zeoVar2 = zeoVar;
                    return zghVar.d(zfdVar2, zeoVar2.a, zgh.e(fcva.ah(zeoVar2.b, zghVar.c(zfdVar2, strF))), new fdae() { // from class: zff
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            return fctx.a;
                        }
                    });
                }
            });
            obj = null;
            i = 0;
        } else {
            fdci fdciVar3 = new fdci();
            fcww fcwwVar = new fcww((byte[]) null);
            if (zfdVar.g) {
                fcww fcwwVar2 = new fcww((byte[]) null);
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    i = 0;
                    if (i2 >= strF.length()) {
                        break;
                    }
                    int iCharCount = Character.charCount(Character.codePointAt(strF, i2));
                    cqmb cqmbVar = this.p;
                    int i4 = iCharCount + i2;
                    fdci fdciVar4 = fdciVar3;
                    String strSubstring = strF.substring(i2, i4);
                    strSubstring.getClass();
                    if (cqmbVar.e(strSubstring)) {
                        if (i2 > i3) {
                            ((ekrd) o.e().h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/text/TextBubbleUiAdapter", "getBasicAnnotationsForScheduledMessage", 711, "TextBubbleUiAdapter.kt")).u("Adding italics for substring [%d, %d)", i3, i2);
                            fcwwVar2.add(new diin(dijs.e, i3, i2, (fdap) null, 24));
                        }
                        i3 = i4;
                    }
                    i2 = i4;
                    fdciVar3 = fdciVar4;
                }
                fdciVar = fdciVar3;
                if (i3 < strF.length()) {
                    ((ekrd) o.e().h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/text/TextBubbleUiAdapter", "getBasicAnnotationsForScheduledMessage", 720, "TextBubbleUiAdapter.kt")).u("Adding italics for substring [%d, %d)", i3, strF.length());
                    fcwwVar2.add(new diin(dijs.e, i3, strF.length(), (fdap) null, 24));
                }
                fcwwVar.addAll(fcva.a(fcwwVar2));
            } else {
                fdciVar = fdciVar3;
                i = 0;
            }
            amwf amwfVar = zfdVar.a;
            if (zgi.a(amwfVar) != null || zgi.b(amwfVar)) {
                String strC2 = amwfVar.c();
                fcwwVar.add(new diin(dijs.d, 0, strF.length() - (strC2 != null ? strC2.length() : i), (fdap) null, 24));
            }
            final List listA = fcva.a(fcwwVar);
            final List listC = c(zfdVar, strF);
            obj = null;
            fcww fcwwVar3 = new fcww((byte[]) null);
            ekqh it = amwfVar.a().iterator();
            it.getClass();
            while (it.hasNext()) {
                final amwe amweVar = (amwe) it.next();
                amwd amwdVarC = amweVar.c();
                if (amwdVarC != null) {
                    switch (amwdVarC) {
                        case UNSPECIFIED:
                        case OTP:
                        case ASSISTANT:
                        case MONEY:
                        case DATE:
                        case NUDGE:
                        case ORIGINAL_TEXT:
                            break;
                        case LINK:
                            int iG = amweVar.g() - 1;
                            if (iG == 1) {
                                fcwwVar3.add(new diin(dijs.c, amweVar.b(), amweVar.a(), (fdap) null, 24));
                                break;
                            } else if (iG == 2) {
                                String strF2 = amweVar.f();
                                if (strF2 == null) {
                                    throw new IllegalArgumentException("Required value was null.");
                                }
                                fcwwVar3.add(new diio(strF2, amweVar.b(), amweVar.a(), new fdap() { // from class: zfe
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdap
                                    public final Object invoke(Object obj2) {
                                        Uri uri = Uri.parse(amweVar.f());
                                        uri.getClass();
                                        this.a.m.invoke(new agdi(uri));
                                        return true;
                                    }
                                }, 24));
                                break;
                            } else {
                                continue;
                            }
                        case CONTACT:
                        case ADDRESS:
                        case EMAIL:
                        case PHONE:
                            fcwwVar3.add(new diin(dijs.c, amweVar.b(), amweVar.a(), (fdap) null, 24));
                            break;
                        case IMAGE:
                            String strF3 = amweVar.f();
                            if (strF3 == null) {
                                throw new IllegalArgumentException("Required value was null.");
                            }
                            fcwwVar3.add(new diim(strF3, null, amweVar.b(), new fdap() { // from class: zfl
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdap
                                public final Object invoke(Object obj2) {
                                    boolean zBooleanValue = ((Boolean) ((cczi) crbf.aC.get()).e()).booleanValue();
                                    zgh zghVar = this.a;
                                    amwe amweVar2 = amweVar;
                                    if (zBooleanValue) {
                                        fdap fdapVar = zghVar.l;
                                        Uri uri = Uri.parse(amweVar2.f());
                                        uri.getClass();
                                        fdapVar.invoke(uri);
                                    } else {
                                        fdap fdapVar2 = zghVar.m;
                                        Uri uri2 = Uri.parse(amweVar2.f());
                                        uri2.getClass();
                                        fdapVar2.invoke(new agdi(uri2));
                                    }
                                    return true;
                                }
                            }, 8));
                            break;
                        case BOLD:
                            fcwwVar3.add(new diin(dijs.d, amweVar.b(), amweVar.a(), (fdap) null, 24));
                            break;
                        case ITALICS:
                            fcwwVar3.add(new diin(dijs.e, amweVar.b(), amweVar.a(), (fdap) null, 24));
                            break;
                        case STRIKETHROUGH:
                            fcwwVar3.add(new diin(dijs.f, amweVar.b(), amweVar.a(), (fdap) null, 24));
                            break;
                        case MONOSPACE:
                            fcwwVar3.add(new diin(dijs.g, amweVar.b(), amweVar.a(), (fdap) null, 24));
                            break;
                        case BULLET:
                            fcwwVar3.add(new diin(dijs.i, amweVar.b(), amweVar.a(), (fdap) null, 24));
                            break;
                        case ORDERED_LIST_ITEM:
                            fcwwVar3.add(new diin(dijs.j, amweVar.b(), amweVar.a(), (fdap) null, 24));
                            break;
                        case HEADER:
                            fcwwVar3.add(new diin(dijs.k, amweVar.b(), amweVar.a(), (fdap) null, 24));
                            break;
                        case CODE_BLOCK:
                            fcwwVar3.add(new diil(amweVar.b(), amweVar.a()));
                            break;
                        case TABLE_HEAD:
                            fcwwVar3.add(new diin(dijs.n, amweVar.b(), amweVar.a(), (fdap) null, 24));
                            break;
                        case TABLE_BODY:
                            fcwwVar3.add(new diin(dijs.o, amweVar.b(), amweVar.a(), (fdap) null, 24));
                            break;
                        case TABLE_ROW:
                            fcwwVar3.add(new diin(dijs.p, amweVar.b(), amweVar.a(), (fdap) null, 24));
                            break;
                        case TABLE_CELL:
                            fcwwVar3.add(new diin(dijs.q, amweVar.b(), amweVar.a(), (fdap) null, 24));
                            break;
                        case MENTION:
                            if (this.A.a()) {
                                fcwwVar3.add(new diin(dijs.r, amweVar.b(), amweVar.a(), new fdap() { // from class: zfm
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdap
                                    public final Object invoke(Object obj2) {
                                        amwe amweVar2 = amweVar;
                                        amweVar2.getClass();
                                        this.a.n.a((ihs) obj2, amweVar2);
                                        return true;
                                    }
                                }, 8));
                                break;
                            } else {
                                break;
                            }
                        default:
                            throw new fctg();
                    }
                }
            }
            final List listA2 = fcva.a(fcwwVar3);
            final fdci fdciVar5 = fdciVar;
            fdciVar5.a = fdvf.a(d(zfdVar, strF, e(fcva.ah(fcva.ah(listA, listC), listA2)), new fdae() { // from class: zfr
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    zgh zghVar = this;
                    auvw.k(fdjxVar, zghVar.f, null, new zfv(zghVar, strF, zfdVar, listA2, listA, fdciVar5, listC, null), 2);
                    return fctx.a;
                }
            }));
            auylVarA = auyp.a((fdvc) fdciVar5.a);
        }
        auyl[] auylVarArr = new auyl[3];
        auylVarArr[i] = auylVarA;
        auylVarArr[1] = auxqVar2;
        auylVarArr[2] = auylVarA2;
        int i5 = i;
        while (i5 < 3) {
            auyl auylVar = auylVarArr[i5];
            if (auylVar != null && !(auylVar instanceof auxq)) {
                auyl[] auylVarArr2 = (auyl[]) fcur.K(auylVarArr).toArray(new auyl[i]);
                zfz zfzVar = new zfz((fdpl[]) Arrays.copyOf(auylVarArr2, auylVarArr2.length), auylVarArr);
                ArrayList arrayList = new ArrayList(3);
                for (int i6 = 0; i6 < 3; i6++) {
                    auyl auylVar2 = auylVarArr[i6];
                    arrayList.add(auylVar2 != null ? auylVar2.b() : obj);
                }
                Object[] array = arrayList.toArray(new Object[0]);
                Object obj2 = array[0];
                dlhu dlhuVar = (dlhu) array[1];
                dlhm dlhmVar = (dlhm) obj2;
                return auyp.b(zfzVar, ((Boolean) array[2]).booleanValue() ? dlhm.l(dlhmVar, null, null, dlhuVar, null, null, false, false, 4194299) : dlhm.l(dlhmVar, null, null, dlhuVar, null, null, false, false, 4192251));
            }
            i5++;
            i = i;
        }
        return new auxq(new zfw(auylVarArr));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Context context, String str, zfd zfdVar, fcxy fcxyVar) throws Throwable {
        zga zgaVar;
        final zfd zfdVar2;
        Object objA;
        final zfd zfdVar3;
        final Spannable spannable;
        boolean z;
        String string;
        boolean z2;
        diip diinVar;
        String string2;
        final zgh zghVar = this;
        if (fcxyVar instanceof zga) {
            zgaVar = (zga) fcxyVar;
            int i = zgaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                zgaVar.c = i - Integer.MIN_VALUE;
            } else {
                zgaVar = new zga(zghVar, fcxyVar);
            }
        }
        Object objC = zgaVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = zgaVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            ListenableFuture listenableFutureA = zghVar.r.a(new SpannableString(str), context);
            zgaVar.d = zfdVar;
            zgaVar.c = 1;
            objC = fdxs.c(listenableFutureA, zgaVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
            zfdVar2 = zfdVar;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zfdVar2 = zgaVar.d;
            fctl.b(objC);
        }
        Pair pair = (Pair) objC;
        final Spannable spannable2 = (Spannable) pair.first;
        ekgp ekgpVar = (ekgp) pair.second;
        if (ekgpVar == null || ekgpVar.isEmpty()) {
            return new fcti(spannable2.toString(), fcvo.a);
        }
        String string3 = spannable2.toString();
        spannable2.getClass();
        if (ekgpVar.isEmpty()) {
            objA = fcvo.a;
        } else {
            fcww fcwwVar = new fcww((byte[]) null);
            ArrayList arrayList = new ArrayList(ekgpVar.size());
            Iterator it = ekgpVar.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                final ClickableSpan clickableSpan = (ClickableSpan) entry.getKey();
                cdrw cdrwVar = (cdrw) entry.getValue();
                final int spanStart = spannable2.getSpanStart(clickableSpan);
                final int spanEnd = spannable2.getSpanEnd(clickableSpan);
                if (cdrwVar == cdrw.WEB_URL) {
                    arhm arhmVar = zghVar.h;
                    if (arhmVar.a()) {
                        string2 = spannable2.subSequence(spanStart, spanEnd).toString();
                        if (string2 == null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        if (!fdgn.G(string2, "://", false)) {
                            string2 = "https://".concat(string2);
                        }
                    } else {
                        string2 = spannable2.subSequence(spanStart, spanEnd).toString();
                        if (string2 == null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                    }
                    String strConcat = (arhmVar.a() || fdgn.G(string2, "://", false)) ? string2 : "https://".concat(String.valueOf(string2));
                    final String str2 = string2;
                    fdap fdapVar = new fdap() { // from class: zfs
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj) {
                            boolean z3;
                            ihs ihsVar = (ihs) obj;
                            final zgh zghVar2 = this.a;
                            if (zghVar2.c.e()) {
                                z3 = false;
                            } else {
                                zfd zfdVar4 = zfdVar2;
                                if (zghVar2.h.a()) {
                                    final String str3 = str2;
                                    zghVar2.d.a(new ctfs(new fdae() { // from class: zfn
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdae
                                        public final Object invoke() {
                                            Uri uri = Uri.parse(str3);
                                            uri.getClass();
                                            zghVar2.m.invoke(new agdi(uri));
                                            return fctx.a;
                                        }
                                    }, zfdVar4.s, str3, !zfdVar4.c, zfdVar4.h, zfdVar4.k, zfdVar4.i, zfdVar4.j, zfdVar4.r.f()));
                                } else {
                                    int i3 = spanEnd;
                                    int i4 = spanStart;
                                    ClickableSpan clickableSpan2 = clickableSpan;
                                    Spannable spannable3 = spannable2;
                                    long j = ihsVar.a;
                                    final agdk agdkVar = new agdk(spannable3, clickableSpan2, i4, i3, Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
                                    zghVar2.d.a(new ctfs(new fdae() { // from class: zfo
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdae
                                        public final Object invoke() {
                                            zghVar2.m.invoke(agdkVar);
                                            return fctx.a;
                                        }
                                    }, zfdVar4.s, agdkVar.toString(), !zfdVar4.c, zfdVar4.h, zfdVar4.k, zfdVar4.i, zfdVar4.j, zfdVar4.r.f()));
                                }
                                z3 = true;
                            }
                            return Boolean.valueOf(z3);
                        }
                    };
                    zfdVar3 = zfdVar2;
                    spannable = spannable2;
                    diinVar = new diio(strConcat, spanStart, spanEnd, str2, false, fdapVar);
                    z2 = true;
                } else {
                    zfdVar3 = zfdVar2;
                    spannable = spannable2;
                    dijs dijsVar = dijs.c;
                    String string4 = spannable.subSequence(spannable.getSpanStart(clickableSpan), spannable.getSpanEnd(clickableSpan)).toString();
                    int iOrdinal = cdrwVar.ordinal();
                    if (iOrdinal == 2) {
                        z = true;
                        string = zghVar.a.getResources().getString(R.string.message_talkback_action_email, string4);
                        string.getClass();
                    } else if (iOrdinal == 3) {
                        z = true;
                        string = zghVar.a.getResources().getString(R.string.message_talkback_action_call, string4);
                        string.getClass();
                    } else if (iOrdinal == 4) {
                        z = true;
                        string = zghVar.a.getResources().getString(R.string.message_talkback_action_address, string4);
                        string.getClass();
                    } else if (iOrdinal == 5) {
                        z = true;
                        string = zghVar.a.getResources().getString(R.string.message_talkback_action_date, string4);
                        string.getClass();
                    } else if (iOrdinal != 6) {
                        z = true;
                        string = zghVar.a.getResources().getString(R.string.message_talkback_action_default, string4);
                        string.getClass();
                    } else {
                        z = true;
                        string = zghVar.a.getResources().getString(R.string.message_talkback_action_date, string4);
                        string.getClass();
                    }
                    z2 = z;
                    diinVar = new diin(dijsVar, spanStart, spanEnd, string, new fdap() { // from class: zft
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj) {
                            final agdk agdkVar;
                            boolean z3;
                            ihs ihsVar = (ihs) obj;
                            final zgh zghVar2 = this.a;
                            if (zghVar2.c.e()) {
                                z3 = false;
                            } else {
                                int i3 = spanEnd;
                                int i4 = spanStart;
                                ClickableSpan clickableSpan2 = clickableSpan;
                                Spannable spannable3 = spannable;
                                if (ihsVar != null && ihs.h(ihsVar.a, 9205357640488583168L)) {
                                    agdkVar = new agdk(spannable3, clickableSpan2, i4, i3, 0.0f, 0.0f);
                                } else {
                                    long j = ihsVar.a;
                                    agdkVar = new agdk(spannable3, clickableSpan2, i4, i3, Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
                                }
                                zfd zfdVar4 = zfdVar3;
                                ctfq ctfqVar = zghVar2.d;
                                fdae fdaeVar = new fdae() { // from class: zfp
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdae
                                    public final Object invoke() {
                                        zghVar2.m.invoke(agdkVar);
                                        return fctx.a;
                                    }
                                };
                                boolean z4 = !zfdVar4.c;
                                bvdk bvdkVar = zfdVar4.r;
                                ctfqVar.a(new ctfs(fdaeVar, zfdVar4.s, agdkVar.toString(), z4, zfdVar4.h, zfdVar4.k, zfdVar4.i, zfdVar4.j, bvdkVar.f()));
                                z3 = true;
                            }
                            return Boolean.valueOf(z3);
                        }
                    });
                }
                arrayList.add(diinVar);
                zghVar = this;
                spannable2 = spannable;
                zfdVar2 = zfdVar3;
            }
            fcwwVar.addAll(arrayList);
            objA = fcva.a(fcwwVar);
        }
        return new fcti(string3, objA);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final List c(zfd zfdVar, String str) {
        fcww fcwwVar = new fcww((byte[]) null);
        ynj ynjVar = zfdVar.m;
        if (ynjVar != null) {
            fcwwVar.addAll(fcva.ao(this.B.a(ynjVar.b, str, ynjVar.a)));
        }
        return fcva.a(fcwwVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final dlhm d(zfd zfdVar, String str, List list, fdae fdaeVar) {
        boolean z;
        amwf amwfVar = zfdVar.a;
        boolean zG = g(amwfVar.c());
        boolean zG2 = g(str);
        List<String> listC = this.p.c(str);
        listC.getClass();
        List listA = null;
        if (!listC.isEmpty() && listC.size() <= ((Number) cwkl.b.e()).intValue()) {
            fcww fcwwVar = new fcww((byte[]) null);
            for (String str2 : listC) {
                fcwwVar.add(new dlgt(str2, this.q.b(str2)));
            }
            listA = fcva.a(fcwwVar);
        }
        List list2 = listA;
        apql apqlVar = this.u;
        dlhx dlhxVar = new dlhx(apqlVar.a(), zfdVar.e, ((eoth) ((aqjd) this.w).a.b()).a("bugle.enable_get_text_with_content_min_width_fix"), this.x.a() && apqlVar.a(), this.y.a());
        fdae fdaeVar2 = zfdVar.p;
        boolean z2 = zfdVar.q;
        dkpc dkpcVar = zfdVar.t;
        dkzl dkzlVar = zfdVar.u;
        if (!crxi.a() ? !(cmde.a().booleanValue() && craf.i) : !((cmdp) this.z.b()).a()) {
            z = false;
        } else {
            ekgb ekgbVarA = amwfVar.a();
            ekgbVarA.getClass();
            if (!ekgbVarA.isEmpty()) {
                Iterator<E> it = ekgbVarA.iterator();
                while (it.hasNext()) {
                    if (((amwe) it.next()).c() == amwd.OTP) {
                        z = true;
                        break;
                    }
                }
                z = false;
            }
        }
        return new dlhm(str, list, zfdVar.f, zG, zfdVar.d, zfdVar.b, zfdVar.c, fdaeVar, zG2, list2, dlhxVar, fdaeVar2, z2, false, dkzlVar, dkpcVar, z, !g(str) || z2, zfdVar.v, 98560);
    }
}

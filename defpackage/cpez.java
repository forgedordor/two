package defpackage;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.data.suggestions.SuggestionData;
import com.google.android.apps.messaging.shared.datamodel.data.suggestions.impl.SmartSuggestionItemSuggestionData;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import com.google.common.util.concurrent.ListenableFuture;
import j$.net.URLDecoder;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cpez {
    public static final cqce a = cqce.g("BugleAnnotation", "MessageAnnotationUtils");
    public static final cczu b = cdag.r(cdag.b, "otp_message_annotations_grammar", new ejxr() { // from class: cpet
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.ejxr
        public final Object get() {
            cqce cqceVar = cpez.a;
            ejgo ejgoVar = (ejgo) ejgp.a.createBuilder();
            ejgr ejgrVar = ejgr.a;
            ejgq ejgqVar = (ejgq) ejgrVar.createBuilder();
            ejgqVar.copyOnWrite();
            ((ejgr) ejgqVar.instance).b = "(?i)((otp|sms|secret|safepass|unique\\s+id|secure|security|authorization|authentication|access|login|verification|confirmation|check|password\\s+reset|one-time|identification|activation|registration|validation)\\s+){1,3}code(\\s+(for(\\s+[^\\s]+){1,3}|you\\s+requested))?(\\s+is:?|:)?\\s+(?-i)([a-z]-|[\"'\\(])?([A-Z0-9]{4,})[\"'\\)]?(\\s|\\.|,)";
            ejgqVar.copyOnWrite();
            ((ejgr) ejgqVar.instance).c = 8;
            ejgqVar.copyOnWrite();
            ((ejgr) ejgqVar.instance).d = "[0-9A-Z]*[0-9][0-9A-Z]*";
            ejgoVar.a(ejgqVar);
            ejgq ejgqVar2 = (ejgq) ejgrVar.createBuilder();
            ejgqVar2.copyOnWrite();
            ((ejgr) ejgqVar2.instance).b = "(?-i)([a-z]-|[\"'\\(])?([A-Z0-9]{4,})[\"'\\)]?(?i)(\\s+is\\s+your)?(\\s+facebook|\\s+messenger){0,2}(\\s+[^\\s]+){0,2}(\\s+(otp|sms|secret|safepass|unique\\s+id|secure|security|authorization|authentication|access|login|verification|confirmation|check|password\\s+reset|one-time|identification|activation|registration|validation)){1,3}\\s+code";
            ejgqVar2.copyOnWrite();
            ((ejgr) ejgqVar2.instance).c = 2;
            ejgqVar2.copyOnWrite();
            ((ejgr) ejgqVar2.instance).d = "[0-9A-Z]*[0-9][0-9A-Z]*";
            ejgoVar.a(ejgqVar2);
            ejgq ejgqVar3 = (ejgq) ejgrVar.createBuilder();
            ejgqVar3.copyOnWrite();
            ((ejgr) ejgqVar3.instance).b = "^(?i)([^\\s]+\\s+)?your\\s+([^\\s]+\\s+){0,2}code(\\s+is:?|:)\\s+(?-i)([a-z]-|[\"'\\(])?([A-Z0-9]{4,})[\"'\\)]?(\\s|\\.)";
            ejgqVar3.copyOnWrite();
            ((ejgr) ejgqVar3.instance).c = 5;
            ejgqVar3.copyOnWrite();
            ((ejgr) ejgqVar3.instance).d = "[0-9A-Z]*[0-9][0-9A-Z]*";
            ejgoVar.a(ejgqVar3);
            ejgq ejgqVar4 = (ejgq) ejgrVar.createBuilder();
            ejgqVar4.copyOnWrite();
            ((ejgr) ejgqVar4.instance).b = "^(?-i)([a-z]-|[\"'\\(])?([A-Z0-9]{4,})[\"'\\)]?(?i)\\s+is\\s+your\\s+([^\\s]+\\s+)?code(\\.|\\s+for|\\s+to)";
            ejgqVar4.copyOnWrite();
            ((ejgr) ejgqVar4.instance).c = 2;
            ejgqVar4.copyOnWrite();
            ((ejgr) ejgqVar4.instance).d = "[0-9A-Z]*[0-9][0-9A-Z]*";
            ejgoVar.a(ejgqVar4);
            ejgq ejgqVar5 = (ejgq) ejgrVar.createBuilder();
            ejgqVar5.copyOnWrite();
            ((ejgr) ejgqVar5.instance).b = "(?i)(enter|use)\\s+(the\\s+|this\\s+)?([^\\s]+\\s+)?code:?\\s+(?-i)([a-z]-|[\"'\\(])?([A-Z0-9]{4,})[\"'\\)]?(?i)\\s+to\\s+(confirm|verify)";
            ejgqVar5.copyOnWrite();
            ((ejgr) ejgqVar5.instance).c = 5;
            ejgqVar5.copyOnWrite();
            ((ejgr) ejgqVar5.instance).d = "[0-9A-Z]*[0-9][0-9A-Z]*";
            ejgoVar.a(ejgqVar5);
            ejgq ejgqVar6 = (ejgq) ejgrVar.createBuilder();
            ejgqVar6.copyOnWrite();
            ((ejgr) ejgqVar6.instance).b = "^(?i)([^\\s]+\\s+)?code(\\s+is:?|:)?\\s+(?-i)([a-z]-|[\"'\\(])?([A-Z0-9]{4,})[\"'\\)]?(\\.|\\s)$";
            ejgqVar6.copyOnWrite();
            ((ejgr) ejgqVar6.instance).c = 4;
            ejgqVar6.copyOnWrite();
            ((ejgr) ejgqVar6.instance).d = "[0-9A-Z]*[0-9][0-9A-Z]*";
            ejgoVar.a(ejgqVar6);
            ejgq ejgqVar7 = (ejgq) ejgrVar.createBuilder();
            ejgqVar7.copyOnWrite();
            ((ejgr) ejgqVar7.instance).b = "^(?i)use\\s+(?-i)([A-Z0-9]{4,})(?i)\\s+as(\\s+your)?(\\s+microsoft\\s+account|\\s+instagram)(\\s+[^\\s]+){0,2}\\s+code";
            ejgqVar7.copyOnWrite();
            ((ejgr) ejgqVar7.instance).c = 1;
            ejgqVar7.copyOnWrite();
            ((ejgr) ejgqVar7.instance).d = "[0-9A-Z]*[0-9][0-9A-Z]*";
            ejgoVar.a(ejgqVar7);
            ejgq ejgqVar8 = (ejgq) ejgrVar.createBuilder();
            ejgqVar8.copyOnWrite();
            ((ejgr) ejgqVar8.instance).b = "^(?i)snapchat\\s+code:\\s+(?-i)([A-Z0-9]{4,})\\.";
            ejgqVar8.copyOnWrite();
            ((ejgr) ejgqVar8.instance).c = 1;
            ejgqVar8.copyOnWrite();
            ((ejgr) ejgqVar8.instance).d = "[0-9A-Z]*[0-9][0-9A-Z]*";
            ejgoVar.a(ejgqVar8);
            ejgq ejgqVar9 = (ejgq) ejgrVar.createBuilder();
            ejgqVar9.copyOnWrite();
            ((ejgr) ejgqVar9.instance).b = "^(?i)enter\\s+this\\s+code\\s+to\\s+reset\\s+your\\s+twitter\\s+password:\\s+(?-i)([A-Z0-9]{4,})\\.?";
            ejgqVar9.copyOnWrite();
            ((ejgr) ejgqVar9.instance).c = 1;
            ejgqVar9.copyOnWrite();
            ((ejgr) ejgqVar9.instance).d = "[0-9A-Z]*[0-9][0-9A-Z]*";
            ejgoVar.a(ejgqVar9);
            return ((ejgp) ejgoVar.build()).toByteArray();
        }
    });
    public final eygg c;
    public final cqyy d;
    public final fcsu e;
    public final fcsu f;
    public final cpfg g = new cpfg();
    public final cqyy h;
    public final eosc i;
    public final eosc j;
    public final fcsu k;
    private final Context l;
    private final fcsu m;
    private final cpen n;
    private final fcsu o;
    private final fcsu p;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cpez(Context context, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, eygg eyggVar, fcsu fcsuVar4, cqyy cqyyVar, cqyy cqyyVar2, eosc eoscVar, eosc eoscVar2, fcsu fcsuVar5, fcsu fcsuVar6) {
        this.l = context;
        this.e = fcsuVar;
        this.f = fcsuVar2;
        this.m = fcsuVar3;
        this.c = eyggVar;
        this.o = fcsuVar4;
        this.n = new cpen(eoscVar2, this);
        this.d = cqyyVar;
        this.h = cqyyVar2;
        this.i = eoscVar;
        this.j = eoscVar2;
        this.k = fcsuVar5;
        this.p = fcsuVar6;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean g(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ezds ezdsVar = (ezds) it.next();
            eyzy eyzyVarB = eyzy.b(ezdsVar.e);
            if (eyzyVarB == null) {
                eyzyVarB = eyzy.UNRECOGNIZED;
            }
            if (eyzyVarB == eyzy.ADDRESS_ANNOTATION && ezdsVar.c == 7) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean i() {
        return ((Boolean) crao.i.e()).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean j() {
        return ((Boolean) crao.b.e()).booleanValue() || k() || ((Boolean) crao.d.e()).booleanValue() || ((Boolean) crao.f.e()).booleanValue() || ((Boolean) crao.g.e()).booleanValue() || ((Boolean) crao.h.e()).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean k() {
        return ((Boolean) crao.c.e()).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju a(String str, final MessageIdType messageIdType, final eyzv eyzvVar) {
        if (TextUtils.isEmpty(str)) {
            return eijx.d(new IllegalArgumentException("otpCode id is null"));
        }
        cssw csswVar = (cssw) this.o.b();
        if (csswVar != null) {
            csswVar.a(str, this.l.getString(R.string.otp_copied_to_clipboard));
        }
        if (!messageIdType.c()) {
            return eijx.g(new Callable() { // from class: cpes
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    cpez cpezVar = this.a;
                    MessageIdType messageIdType2 = messageIdType;
                    eyzv eyzvVar2 = eyzvVar;
                    try {
                        MessageCoreData messageCoreDataW = ((baxe) cpezVar.f.b()).w(messageIdType2);
                        if (messageCoreDataW == null) {
                            cqbd cqbdVarE = cpez.a.e();
                            cqbdVarE.I("Couldn't read message when trying to copy otp code.");
                            cqbdVarE.d(messageIdType2);
                            cqbdVarE.r();
                        } else {
                            eltl eltlVar = (eltl) eltm.a.createBuilder();
                            eltlVar.copyOnWrite();
                            eltm eltmVar = (eltm) eltlVar.instance;
                            eltmVar.d = eyzvVar2.a();
                            eltmVar.b |= 2;
                            eltlVar.copyOnWrite();
                            eltm eltmVar2 = (eltm) eltlVar.instance;
                            eltmVar2.c = 1;
                            eltmVar2.b = 1 | eltmVar2.b;
                            ((ajhd) cpezVar.k.b()).O(messageCoreDataW, (eltm) eltlVar.build());
                        }
                        return null;
                    } catch (Exception e) {
                        cqbd cqbdVarB = cpez.a.b();
                        cqbdVarB.I("Couldn't log otp copy.");
                        cqbdVarB.d(messageIdType2);
                        cqbdVarB.A("actionSource", eyzvVar2);
                        cqbdVarB.s(e);
                        return null;
                    }
                }
            }, this.i);
        }
        cqbd cqbdVarE = a.e();
        cqbdVarE.I("No message id passed");
        cqbdVarE.M("OTP code", str);
        cqbdVarE.r();
        return eijx.d(new IllegalArgumentException("Message id is null"));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju b(String str) {
        return !k() ? eijx.e(null) : this.d.a(str).h(new ejvr() { // from class: cpeq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                cqce cqceVar = cpez.a;
                for (ezds ezdsVar : (List) obj) {
                    if (ezdsVar.c == 7) {
                        return ezdsVar;
                    }
                }
                return null;
            }
        }, this.j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0059 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final eiju c(final String str) {
        eiju eijuVarE;
        final boolean zC;
        Matcher matcher;
        if (str == null || TextUtils.isEmpty(str)) {
            return eijx.e(null);
        }
        if (!csss.b(str)) {
            return eijx.e(null);
        }
        final cpen cpenVar = this.n;
        final Uri uri = Uri.parse(str);
        final ezbc ezbcVar = (ezbc) ezbd.a.createBuilder();
        String path = uri.getPath();
        if (path != null) {
            Matcher matcher2 = cpen.b.matcher(path);
            String str2 = "";
            if (matcher2.find()) {
                try {
                    String strGroup = matcher2.group(1);
                    if (strGroup == null) {
                        strGroup = "";
                    }
                    zC = cpen.c(URLDecoder.decode(strGroup, "UTF-8"), ezbcVar);
                } catch (UnsupportedEncodingException unused) {
                }
                matcher = cpen.a.matcher(path);
                if (matcher.find()) {
                    eijuVarE = eijx.e(Boolean.valueOf(zC));
                } else {
                    try {
                        String strGroup2 = matcher.group(1);
                        if (strGroup2 != null) {
                            str2 = strGroup2;
                        }
                        eijuVarE = cpenVar.a(URLDecoder.decode(str2, "UTF-8"), ezbcVar).h(new ejvr() { // from class: cpei
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.ejvr
                            public final Object apply(Object obj) {
                                Boolean bool = (Boolean) obj;
                                Pattern pattern = cpen.a;
                                boolean z = true;
                                if (!zC && !bool.booleanValue()) {
                                    z = false;
                                }
                                return Boolean.valueOf(z);
                            }
                        }, cpenVar.d);
                    } catch (UnsupportedEncodingException unused2) {
                    }
                }
            } else {
                zC = false;
                matcher = cpen.a.matcher(path);
                if (matcher.find()) {
                }
            }
        } else {
            eijuVarE = eijx.e(false);
        }
        eooz eoozVar = new eooz() { // from class: cpej
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                cpen cpenVar2 = cpenVar;
                ezbc ezbcVar2 = ezbcVar;
                Boolean bool = (Boolean) obj;
                if (bool != null && bool.booleanValue()) {
                    return eijx.e(true);
                }
                String strB = cpen.b(uri, "q");
                if (!TextUtils.isEmpty(strB)) {
                    try {
                        return cpenVar2.a(URLDecoder.decode(strB, "UTF-8"), ezbcVar2);
                    } catch (UnsupportedEncodingException unused3) {
                    }
                }
                return eijx.e(false);
            }
        };
        eosc eoscVar = cpenVar.d;
        return eijuVarE.i(eoozVar, eoscVar).h(new ejvr() { // from class: cpek
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX DEBUG: Multi-variable search result rejected for r0v3, resolved type: MessageType */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                Boolean bool = (Boolean) obj;
                Pattern pattern = cpen.a;
                if (bool != null && bool.booleanValue()) {
                    return true;
                }
                ezbc ezbcVar2 = ezbcVar;
                Uri uri2 = uri;
                String strB = cpen.b(uri2, "ftid");
                if (!TextUtils.isEmpty(strB)) {
                    try {
                        if (cpen.c(URLDecoder.decode(strB, "UTF-8"), ezbcVar2)) {
                            return true;
                        }
                    } catch (UnsupportedEncodingException unused3) {
                    }
                }
                String strB2 = cpen.b(uri2, "cid");
                if (!TextUtils.isEmpty(strB2)) {
                    try {
                        BigInteger bigInteger = new BigInteger(URLDecoder.decode(strB2, "UTF-8"));
                        if (bigInteger.signum() >= 0 && bigInteger.compareTo(cpen.c) <= 0) {
                            ezes ezesVar = (ezes) ezet.a.createBuilder();
                            exbd exbdVar = (exbd) exbe.a.createBuilder();
                            esxj esxjVar = (esxj) esxk.a.createBuilder();
                            esxjVar.copyOnWrite();
                            esxk esxkVar = (esxk) esxjVar.instance;
                            esxkVar.b |= 1;
                            esxkVar.c = 0L;
                            long jLongValue = bigInteger.longValue();
                            esxjVar.copyOnWrite();
                            esxk esxkVar2 = (esxk) esxjVar.instance;
                            esxkVar2.b |= 2;
                            esxkVar2.d = jLongValue;
                            exbdVar.copyOnWrite();
                            exbe exbeVar = (exbe) exbdVar.instance;
                            esxk esxkVar3 = (esxk) esxjVar.build();
                            esxkVar3.getClass();
                            exbeVar.c = esxkVar3;
                            exbeVar.b = 1 | exbeVar.b;
                            String strA = eusb.a((exbe) exbdVar.build());
                            ezesVar.copyOnWrite();
                            ((ezet) ezesVar.instance).e = strA;
                            ezbcVar2.copyOnWrite();
                            ezbd ezbdVar = (ezbd) ezbcVar2.instance;
                            ezet ezetVar = (ezet) ezesVar.build();
                            ezbd ezbdVar2 = ezbd.a;
                            ezetVar.getClass();
                            ezbdVar.e = ezetVar;
                            ezbdVar.b |= 4;
                            return true;
                        }
                    } catch (UnsupportedEncodingException | NumberFormatException unused4) {
                    }
                }
                return false;
            }
        }, eoscVar).h(new ejvr() { // from class: cpel
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                Boolean bool = (Boolean) obj;
                Pattern pattern = cpen.a;
                if (bool == null || !bool.booleanValue()) {
                    return null;
                }
                ezbc ezbcVar2 = ezbcVar;
                ezet ezetVar = ((ezbd) ezbcVar2.instance).e;
                if (ezetVar == null) {
                    ezetVar = ezet.a;
                }
                String str3 = str;
                ezes ezesVar = (ezes) ezetVar.toBuilder();
                ezesVar.copyOnWrite();
                ((ezet) ezesVar.instance).f = str3;
                ezbcVar2.copyOnWrite();
                ezbd ezbdVar = (ezbd) ezbcVar2.instance;
                ezet ezetVar2 = (ezet) ezesVar.build();
                ezetVar2.getClass();
                ezbdVar.e = ezetVar2;
                ezbdVar.b |= 4;
                return (ezbd) ezbcVar2.build();
            }
        }, eoscVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final elij d(MessageCoreData messageCoreData, String str, eyzy eyzyVar) {
        ParticipantsTable.BindData bindDataB = ((bbca) this.m.b()).b(messageCoreData.aB());
        elih elihVar = (elih) elij.a.createBuilder();
        int iQ = bindDataB != null ? bbbd.q(bindDataB) : 1;
        elihVar.copyOnWrite();
        elij elijVar = (elij) elihVar.instance;
        elijVar.d = iQ - 1;
        elijVar.b |= 2;
        boolean z = false;
        if (bindDataB != null && TextUtils.isEmpty(bindDataB.S())) {
            z = true;
        }
        elihVar.copyOnWrite();
        elij elijVar2 = (elij) elihVar.instance;
        elijVar2.b |= 4;
        elijVar2.e = z;
        elihVar.copyOnWrite();
        elij elijVar3 = (elij) elihVar.instance;
        elijVar3.c = eyzyVar.a();
        elijVar3.b |= 1;
        elihVar.copyOnWrite();
        elij elijVar4 = (elij) elihVar.instance;
        elijVar4.b |= 64;
        elijVar4.h = str;
        return (elij) elihVar.build();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(SuggestionData suggestionData, eyzv eyzvVar) {
        if (suggestionData instanceof SmartSuggestionItemSuggestionData) {
            ezgi ezgiVar = ((SmartSuggestionItemSuggestionData) suggestionData).c;
            String str = (ezgiVar.c == 18 ? (ezei) ezgiVar.d : ezei.a).b;
            ezgg ezggVar = ezgiVar.e;
            if (ezggVar == null) {
                ezggVar = ezgg.b;
            }
            MessageIdType messageIdTypeB = bary.b(ezggVar.m);
            ezgg ezggVar2 = ezgiVar.e;
            if (ezggVar2 == null) {
                ezggVar2 = ezgg.b;
            }
            ConversationIdType conversationIdTypeB = barn.b(ezggVar2.n);
            eika.l(a(str, messageIdTypeB, eyzvVar), auwc.a(new cpey()), this.i);
            if (conversationIdTypeB.b()) {
                return;
            }
            ((aypj) this.p.b()).e(conversationIdTypeB);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(MessageCoreData messageCoreData) {
        ezds ezdsVarB;
        if (h() && (ezdsVarB = ((cpfc) this.c.b()).b(messageCoreData, true)) != null) {
            ((cqyx) this.e.b()).b(messageCoreData.A(), messageCoreData.C(), ekgb.r(ezdsVarB));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean h() {
        return ((cpfc) this.c.b()).c((byte[]) b.e());
    }
}

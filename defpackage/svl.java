package defpackage;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.MessageId;
import j$.util.Optional;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class svl implements suz {
    public static final eksp a = eksp.c("BugleVmt");
    public final Context b;
    public final ajmh c;
    private final fdjx d;
    private final sux e;
    private final ahax f;
    private final afzc g;
    private final aaft h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public svl(Context context, fdjx fdjxVar, sux suxVar, aaft aaftVar, ahax ahaxVar, afzc afzcVar, ajmh ajmhVar) {
        context.getClass();
        fdjxVar.getClass();
        aaftVar.getClass();
        ahaxVar.getClass();
        afzcVar.getClass();
        ajmhVar.getClass();
        this.b = context;
        this.d = fdjxVar;
        this.e = suxVar;
        this.h = aaftVar;
        this.f = ahaxVar;
        this.g = afzcVar;
        this.c = ajmhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final int j(aooa aooaVar) {
        if (aooaVar instanceof aony) {
            aont aontVar = ((aony) aooaVar).a;
            if (aontVar instanceof aons) {
                return R.string.install_transcription_host_snackbar;
            }
            if (aontVar instanceof aonr) {
                return R.string.update_transcription_host_snackbar;
            }
            throw new fctg();
        }
        if (!(aooaVar instanceof aonz)) {
            throw new fctg();
        }
        aonz aonzVar = (aonz) aooaVar;
        int i = aonzVar.b - 1;
        if (i == 0) {
            return R.string.language_model_unsupported_snackbar;
        }
        if (i == 2 || i == 3) {
            return R.string.language_model_downloading_snackbar;
        }
        throw new IllegalStateException("Language pack for " + aonzVar.a.toLanguageTag() + " is available, an error should not have been returned.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Object k(int i, int i2, int i3, fcxy fcxyVar) {
        fdiu fdiuVar = new fdiu(fcym.c(fcxyVar), 1);
        fdiuVar.B();
        this.f.d(true, new svc(this, i, i2, i3, fdiuVar));
        return fdiuVar.m();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.suz
    public final void a(MessageId messageId) {
        auvw.k(this.d, null, null, new svi(messageId, this, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        svd svdVar;
        if (fcxyVar instanceof svd) {
            svdVar = (svd) fcxyVar;
            int i = svdVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                svdVar.d = i - Integer.MIN_VALUE;
            } else {
                svdVar = new svd(this, fcxyVar);
            }
        }
        Object objK = svdVar.b;
        Object obj = fcyl.a;
        int i2 = svdVar.d;
        if (i2 == 0) {
            fctl.b(objK);
            svdVar.d = 1;
            objK = k(R.string.install_google_app_title, R.string.install_transcription_host_message, R.string.install_google_app_action, svdVar);
            if (objK != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = svdVar.a;
            fctl.b(objK);
            return obj2;
        }
        fctl.b(objK);
        if (((Boolean) objK).booleanValue()) {
            svdVar.a = objK;
            svdVar.d = 2;
            if (f("com.google.android.googlequicksearchbox", svdVar) == obj) {
                return obj;
            }
        }
        return objK;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fcxy fcxyVar) throws Throwable {
        sve sveVar;
        if (fcxyVar instanceof sve) {
            sveVar = (sve) fcxyVar;
            int i = sveVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                sveVar.d = i - Integer.MIN_VALUE;
            } else {
                sveVar = new sve(this, fcxyVar);
            }
        }
        Object objK = sveVar.b;
        Object obj = fcyl.a;
        int i2 = sveVar.d;
        if (i2 == 0) {
            fctl.b(objK);
            sveVar.d = 1;
            objK = k(R.string.update_google_app_title, R.string.update_transcription_host_message, R.string.update_google_app_action, sveVar);
            if (objK != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = sveVar.a;
            fctl.b(objK);
            return obj2;
        }
        fctl.b(objK);
        if (((Boolean) objK).booleanValue()) {
            sveVar.a = objK;
            sveVar.d = 2;
            if (f("com.google.android.googlequicksearchbox", sveVar) == obj) {
                return obj;
            }
        }
        return objK;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fcxy fcxyVar) throws Throwable {
        svf svfVar;
        if (fcxyVar instanceof svf) {
            svfVar = (svf) fcxyVar;
            int i = svfVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                svfVar.d = i - Integer.MIN_VALUE;
            } else {
                svfVar = new svf(this, fcxyVar);
            }
        }
        Object objK = svfVar.b;
        Object obj = fcyl.a;
        int i2 = svfVar.d;
        if (i2 == 0) {
            fctl.b(objK);
            svfVar.d = 1;
            objK = k(R.string.install_speech_services_title, R.string.install_transcription_host_message, R.string.install_speech_services_action, svfVar);
            if (objK != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = svfVar.a;
            fctl.b(objK);
            return obj2;
        }
        fctl.b(objK);
        if (((Boolean) objK).booleanValue()) {
            svfVar.a = objK;
            svfVar.d = 2;
            if (f("com.google.android.tts", svfVar) == obj) {
                return obj;
            }
        }
        return objK;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(fcxy fcxyVar) throws Throwable {
        svg svgVar;
        if (fcxyVar instanceof svg) {
            svgVar = (svg) fcxyVar;
            int i = svgVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                svgVar.d = i - Integer.MIN_VALUE;
            } else {
                svgVar = new svg(this, fcxyVar);
            }
        }
        Object objK = svgVar.b;
        Object obj = fcyl.a;
        int i2 = svgVar.d;
        if (i2 == 0) {
            fctl.b(objK);
            svgVar.d = 1;
            objK = k(R.string.update_speech_services_title, R.string.update_transcription_host_message, R.string.update_speech_services_action, svgVar);
            if (objK != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = svgVar.a;
            fctl.b(objK);
            return obj2;
        }
        fctl.b(objK);
        if (((Boolean) objK).booleanValue()) {
            svgVar.a = objK;
            svgVar.d = 2;
            if (f("com.google.android.tts", svgVar) == obj) {
                return obj;
            }
        }
        return objK;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006f, code lost:
    
        if (r12 != r1) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009e, code lost:
    
        if (r12 != r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a0, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(String str, fcxy fcxyVar) throws Throwable {
        svh svhVar;
        if (fcxyVar instanceof svh) {
            svhVar = (svh) fcxyVar;
            int i = svhVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                svhVar.c = i - Integer.MIN_VALUE;
            } else {
                svhVar = new svh(this, fcxyVar);
            }
        }
        Object objF = svhVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = svhVar.c;
        try {
        } catch (ActivityNotFoundException unused) {
            afzc afzcVar = this.g;
            agau agauVar = new agau("App Marketplace Web", new aeo(), new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=".concat(String.valueOf(str)))));
            svhVar.d = null;
            svhVar.c = 2;
            objF = afzcVar.f(agauVar, svhVar);
        }
        if (i2 == 0) {
            fctl.b(objF);
            ((eksl) a.h()).t("Opening marketplace for package %s", str);
            afzc afzcVar2 = this.g;
            agau agauVar2 = new agau("App Marketplace", new aeo(), new Intent("android.intent.action.VIEW", Uri.parse(a.v(str, "market://details?id="))));
            svhVar.d = str;
            svhVar.c = 1;
            objF = afzcVar2.f(agauVar2, svhVar);
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objF);
                return fctx.a;
            }
            str = svhVar.d;
            fctl.b(objF);
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object g(int i, fcxy fcxyVar) {
        String string = this.b.getString(i);
        string.getClass();
        Object objA = this.h.a(new aafw(string, null, true, 0, null, 117), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007b, code lost:
    
        if (r8 == r1) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b4, code lost:
    
        if (r9 != r1) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(Locale locale, fcxy fcxyVar) throws Throwable {
        svj svjVar;
        if (fcxyVar instanceof svj) {
            svjVar = (svj) fcxyVar;
            int i = svjVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                svjVar.c = i - Integer.MIN_VALUE;
            } else {
                svjVar = new svj(this, fcxyVar);
            }
        }
        Object objF = svjVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = svjVar.c;
        if (i2 != 0) {
            if (i2 == 1) {
                fctl.b(objF);
                return fctx.a;
            }
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objF);
            return fctx.a;
        }
        fctl.b(objF);
        cczi ccziVar = stt.a;
        if (stt.a(this.b)) {
            ((eksl) a.h()).t("Triggering AiAi language model download for locale %s", locale.toLanguageTag());
            sux suxVar = this.e;
            svjVar.c = 1;
            if (!((Optional) suxVar.c.b()).isPresent() || (objA = fdin.a(eicg.a(suxVar.g), new suw(null, suxVar, locale), svjVar)) != fcylVar) {
                Object objA = fctx.a;
            }
        } else {
            ((eksl) a.h()).t("Triggering host app language model download for locale %s", locale.toLanguageTag());
            afzc afzcVar = this.g;
            agau agauVar = new agau("soda_download_".concat(String.valueOf(locale.toLanguageTag())), new sut(this.e), locale);
            svjVar.c = 2;
            objF = afzcVar.f(agauVar, svjVar);
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0059, code lost:
    
        if (g(r6, r0) == r1) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(aonz aonzVar, fcxy fcxyVar) throws Throwable {
        svk svkVar;
        if (fcxyVar instanceof svk) {
            svkVar = (svk) fcxyVar;
            int i = svkVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                svkVar.c = i - Integer.MIN_VALUE;
            } else {
                svkVar = new svk(this, fcxyVar);
            }
        }
        Object obj = svkVar.a;
        Object obj2 = fcyl.a;
        int i2 = svkVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            if (aonzVar.b == 4) {
                Locale locale = aonzVar.a;
                svkVar.d = aonzVar;
                svkVar.c = 1;
                if (h(locale, svkVar) != obj2) {
                }
                return obj2;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj);
                return false;
            }
            aonzVar = svkVar.d;
            fctl.b(obj);
        }
        int iJ = j(aonzVar);
        svkVar.d = null;
        svkVar.c = 2;
    }
}

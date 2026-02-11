package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import j$.util.DesugarCollections;
import java.util.Locale;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class svu implements aoof {
    public static final eksp a = eksp.c("BugleVmt");
    public final fcyh b;
    public final Context c;
    public final sxm d;
    public final sux e;
    public final bxlc f;
    public final fcsu g;
    public final fcsu h;
    private final fcyh i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public svu(fcyh fcyhVar, fcyh fcyhVar2, Context context, sxm sxmVar, sux suxVar, bxlc bxlcVar, fcsu fcsuVar, fcsu fcsuVar2) {
        fcyhVar.getClass();
        fcyhVar2.getClass();
        context.getClass();
        bxlcVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        this.i = fcyhVar;
        this.b = fcyhVar2;
        this.c = context;
        this.d = sxmVar;
        this.e = suxVar;
        this.f = bxlcVar;
        this.g = fcsuVar;
        this.h = fcsuVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Locale locale, fcxy fcxyVar) {
        svn svnVar;
        if (fcxyVar instanceof svn) {
            svnVar = (svn) fcxyVar;
            int i = svnVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                svnVar.c = i - Integer.MIN_VALUE;
            } else {
                svnVar = new svn(this, fcxyVar);
            }
        }
        Object objA = svnVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = svnVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            sux suxVar = this.e;
            svnVar.d = locale;
            svnVar.c = 1;
            objA = suxVar.a() ? fdin.a(eicg.a(suxVar.g), new sup(null, suxVar), svnVar) : fdin.a(eicg.a(suxVar.e), new sus(null, suxVar), svnVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            locale = svnVar.d;
            fctl.b(objA);
        }
        Map map = (Map) objA;
        return map.containsKey(locale) ? fcwa.e(map, locale) : new aonx(locale, -1, 1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aoof
    public final Object b(aoog aoogVar, fcxy fcxyVar) {
        return fdin.a(eicg.a(this.i), new svo(null, this, aoogVar), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(ConversationIdType conversationIdType, fcxy fcxyVar) {
        svr svrVar;
        Locale localeC;
        Map mapUnmodifiableMap;
        if (fcxyVar instanceof svr) {
            svrVar = (svr) fcxyVar;
            int i = svrVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                svrVar.c = i - Integer.MIN_VALUE;
            } else {
                svrVar = new svr(this, fcxyVar);
            }
        }
        Object objA = svrVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = svrVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            if (!((Boolean) ((cczi) stu.c.get()).e()).booleanValue()) {
                localeC = craf.c(this.c);
                mapUnmodifiableMap = DesugarCollections.unmodifiableMap(((stq) stt.c.e()).b);
                mapUnmodifiableMap.getClass();
                if (mapUnmodifiableMap.containsKey(localeC.toLanguageTag())) {
                    Locale localeStripExtensions = localeC.stripExtensions();
                    localeStripExtensions.getClass();
                    return localeStripExtensions;
                }
                Locale localeForLanguageTag = Locale.forLanguageTag((String) fcwa.e(mapUnmodifiableMap, localeC.toLanguageTag()));
                localeForLanguageTag.getClass();
                ((eksl) a.h()).D("Language %s has been replaced with %s.", localeC.toLanguageTag(), localeForLanguageTag.toLanguageTag());
                return localeForLanguageTag;
            }
            fcyh fcyhVarA = eicg.a(this.b);
            svq svqVar = new svq(null, this, conversationIdType);
            svrVar.c = 1;
            objA = fdin.a(fcyhVarA, svqVar, svrVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        localeC = (Locale) objA;
        mapUnmodifiableMap = DesugarCollections.unmodifiableMap(((stq) stt.c.e()).b);
        mapUnmodifiableMap.getClass();
        if (mapUnmodifiableMap.containsKey(localeC.toLanguageTag())) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object d(aonp aonpVar, aoog aoogVar, Locale locale, fcxy fcxyVar) {
        Object objA = fdin.a(eicg.a(this.b), new svs(null, this, aoogVar, aonpVar, locale), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }
}

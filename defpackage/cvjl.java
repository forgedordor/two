package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.StateListDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.util.StateSet;
import com.google.android.apps.messaging.R;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cvjl implements cqci {
    public final Resources a;
    private final Context b;
    private final fcsu c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cvjl(Context context, fcsu fcsuVar) throws Resources.NotFoundException {
        this.b = context;
        this.a = context.getResources();
        this.c = fcsuVar;
        g();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int a(String str) {
        switch (str) {
            case "application/pdf":
                return R.drawable.quantum_ic_drive_pdf_black_24;
            case "text/calendar":
            case "text/x-vCalendar":
            case "text/x-vcalendar":
            case "application/ics":
            case "application/vcs":
            case "application/hbs-vcs":
                return R.drawable.quantum_ic_event_black_24;
            case "application/msword":
            case "application/vnd.openxmlformats-officedocument.wordprocessingml.document":
                return R.drawable.quantum_ic_drive_document_black_24;
            case "application/vnd.ms-powerpoint":
            case "application/vnd.openxmlformats-officedocument.presentationml.presentation":
                return R.drawable.quantum_ic_drive_presentation_black_24;
            case "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet":
                return R.drawable.quantum_ic_drive_spreadsheet_black_24;
            case "application/txt":
                return R.drawable.quantum_ic_drive_text_black_24;
            default:
                return R.drawable.quantum_ic_insert_drive_file_white_24;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int b(Context context) {
        return eehg.d(context, R.attr.colorPrimaryBrandIcon, "ConversationDrawables");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Drawable c(Context context) {
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        int dimension = (int) context.getResources().getDimension(R.dimen.file_icon_background_size);
        shapeDrawable.setIntrinsicHeight(dimension);
        shapeDrawable.setIntrinsicWidth(dimension);
        return cqsu.i(context, shapeDrawable, eehg.d(context, R.attr.colorPrimaryBrandIcon, "ConversationDrawables"));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static GradientDrawable f(int i) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(i);
        return gradientDrawable;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Drawable d(Context context, int i, boolean z) {
        Drawable drawableA;
        if (z) {
            bwdo bwdoVar = (bwdo) this.c.b();
            Optional optional = bwdoVar.b;
            if (optional.isEmpty()) {
                throw new IllegalStateException("Cannot provide scheduled send button icon with missing ScheduledSendResources. Is the module missing?");
            }
            Context context2 = bwdoVar.a;
            optional.get();
            drawableA = context2.getDrawable(R.drawable.scheduled_send_button_icon);
            drawableA.getClass();
        } else {
            drawableA = ((bwdo) this.c.b()).a(i);
        }
        Drawable drawableI = cqsu.i(context, drawableA, b(context));
        Drawable drawableI2 = cqsu.i(context, drawableA, context.getColor(R.color.c2o_send_button_disabled_color_m2));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{-16842910}, drawableI2);
        stateListDrawable.addState(StateSet.WILD_CARD, drawableI);
        return stateListDrawable;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Drawable e() {
        return f(this.b.getColor(R.color.primary_brand_icon_color));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g() throws Resources.NotFoundException {
        Resources resources = this.a;
        resources.getDimension(R.dimen.conversation_bubble_small_corner);
        resources.getDimension(R.dimen.conversation_bubble_large_corner);
    }

    @Override // defpackage.cqci
    public final void i(int i) {
    }
}

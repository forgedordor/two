package defpackage;

import android.location.Location;
import android.util.Log;
import com.android.vcard.VCardConstants;
import java.io.InputStream;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class bob {
    public static final String a = "bob";
    public final lru d;
    private static final ThreadLocal e = new bnx();
    private static final ThreadLocal f = new bny();
    private static final ThreadLocal g = new bnz();
    public static final List b = Arrays.asList("ImageWidth", "ImageLength", "BitsPerSample", "Compression", "PhotometricInterpretation", "Orientation", "SamplesPerPixel", "PlanarConfiguration", "YCbCrSubSampling", "YCbCrPositioning", "XResolution", "YResolution", "ResolutionUnit", "StripOffsets", "RowsPerStrip", "StripByteCounts", "JPEGInterchangeFormat", "JPEGInterchangeFormatLength", "TransferFunction", "WhitePoint", "PrimaryChromaticities", "YCbCrCoefficients", "ReferenceBlackWhite", "DateTime", "ImageDescription", "Make", "Model", "Software", "Artist", "Copyright", "ExifVersion", "FlashpixVersion", "ColorSpace", "Gamma", "PixelXDimension", "PixelYDimension", "ComponentsConfiguration", "CompressedBitsPerPixel", "MakerNote", "UserComment", "RelatedSoundFile", "DateTimeOriginal", "DateTimeDigitized", "OffsetTime", "OffsetTimeOriginal", "OffsetTimeDigitized", "SubSecTime", "SubSecTimeOriginal", "SubSecTimeDigitized", "ExposureTime", "FNumber", "ExposureProgram", "SpectralSensitivity", "PhotographicSensitivity", "OECF", "SensitivityType", "StandardOutputSensitivity", "RecommendedExposureIndex", "ISOSpeed", "ISOSpeedLatitudeyyy", "ISOSpeedLatitudezzz", "ShutterSpeedValue", "ApertureValue", "BrightnessValue", "ExposureBiasValue", "MaxApertureValue", "SubjectDistance", "MeteringMode", "LightSource", "Flash", "SubjectArea", "FocalLength", "FlashEnergy", "SpatialFrequencyResponse", "FocalPlaneXResolution", "FocalPlaneYResolution", "FocalPlaneResolutionUnit", "SubjectLocation", "ExposureIndex", "SensingMethod", "FileSource", "SceneType", "CFAPattern", "CustomRendered", "ExposureMode", "WhiteBalance", "DigitalZoomRatio", "FocalLengthIn35mmFilm", "SceneCaptureType", "GainControl", "Contrast", "Saturation", "Sharpness", "DeviceSettingDescription", "SubjectDistanceRange", "ImageUniqueID", "CameraOwnerName", "BodySerialNumber", "LensSpecification", "LensMake", "LensModel", "LensSerialNumber", "GPSVersionID", "GPSLatitudeRef", "GPSLatitude", "GPSLongitudeRef", "GPSLongitude", "GPSAltitudeRef", "GPSAltitude", "GPSTimeStamp", "GPSSatellites", "GPSStatus", "GPSMeasureMode", "GPSDOP", "GPSSpeedRef", "GPSSpeed", "GPSTrackRef", "GPSTrack", "GPSImgDirectionRef", "GPSImgDirection", "GPSMapDatum", "GPSDestLatitudeRef", "GPSDestLatitude", "GPSDestLongitudeRef", "GPSDestLongitude", "GPSDestBearingRef", "GPSDestBearing", "GPSDestDistanceRef", "GPSDestDistance", "GPSProcessingMethod", "GPSAreaInformation", "GPSDateStamp", "GPSDifferential", "GPSHPositioningError", "InteroperabilityIndex", "ThumbnailImageLength", "ThumbnailImageWidth", "ThumbnailOrientation", "DNGVersion", "DefaultCropSize", "ThumbnailImage", "PreviewImageStart", "PreviewImageLength", "AspectFrame", "SensorBottomBorder", "SensorLeftBorder", "SensorRightBorder", "SensorTopBorder", "ISO", "JpgFromRaw", "Xmp", "NewSubfileType", "SubfileType");
    public static final List c = Arrays.asList("ImageWidth", "ImageLength", "PixelXDimension", "PixelYDimension", "Compression", "JPEGInterchangeFormat", "JPEGInterchangeFormatLength", "ThumbnailImageLength", "ThumbnailImageWidth", "ThumbnailOrientation");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bob(lru lruVar) {
        this.d = lruVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static bob c(InputStream inputStream) {
        return new bob(new lru(inputStream));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static Date e(String str) {
        return ((SimpleDateFormat) g.get()).parse(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final long f(String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return e(str).getTime();
        } catch (ParseException unused) {
            return -1L;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final long g(String str, String str2) {
        if (str == null && str2 == null) {
            return -1L;
        }
        if (str2 == null) {
            try {
                return ((SimpleDateFormat) e.get()).parse(str).getTime();
            } catch (ParseException unused) {
                return -1L;
            }
        }
        if (str != null) {
            return f(a.q(str2, str, " "));
        }
        try {
            return ((SimpleDateFormat) f.get()).parse(str2).getTime();
        } catch (ParseException unused2) {
            return -1L;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int a() {
        return this.d.c("Orientation", 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int b() {
        switch (a()) {
            case 3:
            case 4:
                return 180;
            case 5:
                return 270;
            case 6:
            case 7:
                return 90;
            case 8:
                return 270;
            default:
                return 0;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = ((SimpleDateFormat) g.get()).format(new Date(jCurrentTimeMillis));
        lru lruVar = this.d;
        lruVar.g("DateTime", str);
        try {
            lruVar.g("SubSecTime", Long.toString(jCurrentTimeMillis - e(str).getTime()));
        } catch (ParseException unused) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0149, code lost:
    
        if (r8.equals("M") != false) goto L61;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0174  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() throws NumberFormatException {
        boolean z;
        boolean z2;
        char c2;
        double[] dArr;
        double dB;
        double d;
        String strE;
        Integer num;
        Location location;
        Integer num2;
        Boolean bool;
        long jF;
        Locale locale = Locale.ENGLISH;
        lru lruVar = this.d;
        Integer numValueOf = Integer.valueOf(lruVar.c("ImageWidth", 0));
        Integer numValueOf2 = Integer.valueOf(lruVar.c("ImageLength", 0));
        Integer numValueOf3 = Integer.valueOf(b());
        switch (a()) {
            case 2:
            case 3:
            case 6:
            case 8:
            default:
                z = false;
                break;
            case 4:
            case 5:
            case 7:
                z = true;
                break;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        switch (a()) {
            case 2:
                z2 = true;
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            default:
                z2 = false;
                break;
        }
        Boolean boolValueOf2 = Boolean.valueOf(z2);
        String strE2 = lruVar.e("GPSProcessingMethod");
        String strE3 = lruVar.e("GPSLatitude");
        String strE4 = lruVar.e("GPSLatitudeRef");
        String strE5 = lruVar.e("GPSLongitude");
        String strE6 = lruVar.e("GPSLongitudeRef");
        if (strE3 != null && strE4 != null && strE5 != null && strE6 != null) {
            try {
                c2 = 3;
            } catch (IllegalArgumentException unused) {
                c2 = 3;
            }
            try {
                dArr = new double[]{lru.a(strE3, strE4), lru.a(strE5, strE6)};
            } catch (IllegalArgumentException unused2) {
                Object[] objArr = new Object[4];
                objArr[0] = strE3;
                objArr[1] = strE4;
                objArr[2] = strE5;
                objArr[c2] = strE6;
                Log.w("ExifInterface", "Latitude/longitude values are not parsable. ".concat(String.valueOf(String.format("latValue=%s, latRef=%s, lngValue=%s, lngRef=%s", objArr))));
                dArr = null;
                lru lruVar2 = this.d;
                dB = lruVar2.b("GPSAltitude", -1.0d);
                int iC = lruVar2.c("GPSAltitudeRef", -1);
                if (dB < 0.0d) {
                }
                double dB2 = lruVar2.b("GPSSpeed", 0.0d);
                strE = lruVar2.e("GPSSpeedRef");
                if (strE == null) {
                }
                long jG = g(lruVar2.e("GPSDateStamp"), lruVar2.e("GPSTimeStamp"));
                long j = -1;
                if (dArr == null) {
                }
                jF = f(lruVar2.e("DateTimeOriginal"));
                if (jF != -1) {
                }
                Long lValueOf = Long.valueOf(j);
                String strE7 = this.d.e("ImageDescription");
                Object[] objArr2 = new Object[8];
                objArr2[0] = num;
                objArr2[1] = numValueOf2;
                objArr2[2] = num2;
                objArr2[c2] = bool;
                objArr2[4] = boolValueOf2;
                objArr2[5] = location;
                objArr2[6] = lValueOf;
                objArr2[7] = strE7;
                return String.format(locale, "Exif{width=%s, height=%s, rotation=%d, isFlippedVertically=%s, isFlippedHorizontally=%s, location=%s, timestamp=%s, description=%s}", objArr2);
            }
            lru lruVar22 = this.d;
            dB = lruVar22.b("GPSAltitude", -1.0d);
            int iC2 = lruVar22.c("GPSAltitudeRef", -1);
            if (dB < 0.0d || iC2 < 0) {
                d = 0.0d;
            } else {
                d = (iC2 != 1 ? 1 : -1) * dB;
            }
            double dB22 = lruVar22.b("GPSSpeed", 0.0d);
            strE = lruVar22.e("GPSSpeedRef");
            if (strE == null) {
                strE = "K";
            }
            long jG2 = g(lruVar22.e("GPSDateStamp"), lruVar22.e("GPSTimeStamp"));
            long j2 = -1;
            if (dArr == null) {
                num = numValueOf;
                location = null;
                num2 = numValueOf3;
                bool = boolValueOf;
            } else {
                if (strE2 == null) {
                    strE2 = a;
                }
                num = numValueOf;
                location = new Location(strE2);
                num2 = numValueOf3;
                bool = boolValueOf;
                location.setLatitude(dArr[0]);
                location.setLongitude(dArr[1]);
                if (d != 0.0d) {
                    location.setAltitude(d);
                }
                if (dB22 != 0.0d) {
                    int iHashCode = strE.hashCode();
                    if (iHashCode == 75) {
                        strE.equals("K");
                    } else if (iHashCode != 77) {
                        double d2 = (iHashCode == 78 && strE.equals(VCardConstants.PROPERTY_N)) ? 1.15078d : 0.621371d;
                        dB22 *= d2;
                        location.setSpeed((float) boa.a(dB22));
                    }
                    dB22 *= d2;
                    location.setSpeed((float) boa.a(dB22));
                }
                if (jG2 != -1) {
                    location.setTime(jG2);
                }
            }
            jF = f(lruVar22.e("DateTimeOriginal"));
            if (jF != -1) {
                String strE8 = lruVar22.e("SubSecTimeOriginal");
                if (strE8 != null) {
                    try {
                        long j3 = Long.parseLong(strE8);
                        while (j3 > 1000) {
                            j3 /= 10;
                        }
                        jF += j3;
                    } catch (NumberFormatException unused3) {
                    }
                }
                j2 = jF;
            }
            Long lValueOf2 = Long.valueOf(j2);
            String strE72 = this.d.e("ImageDescription");
            Object[] objArr22 = new Object[8];
            objArr22[0] = num;
            objArr22[1] = numValueOf2;
            objArr22[2] = num2;
            objArr22[c2] = bool;
            objArr22[4] = boolValueOf2;
            objArr22[5] = location;
            objArr22[6] = lValueOf2;
            objArr22[7] = strE72;
            return String.format(locale, "Exif{width=%s, height=%s, rotation=%d, isFlippedVertically=%s, isFlippedHorizontally=%s, location=%s, timestamp=%s, description=%s}", objArr22);
        }
        c2 = 3;
        dArr = null;
        lru lruVar222 = this.d;
        dB = lruVar222.b("GPSAltitude", -1.0d);
        int iC22 = lruVar222.c("GPSAltitudeRef", -1);
        if (dB < 0.0d) {
            d = 0.0d;
        }
        double dB222 = lruVar222.b("GPSSpeed", 0.0d);
        strE = lruVar222.e("GPSSpeedRef");
        if (strE == null) {
        }
        long jG22 = g(lruVar222.e("GPSDateStamp"), lruVar222.e("GPSTimeStamp"));
        long j22 = -1;
        if (dArr == null) {
        }
        jF = f(lruVar222.e("DateTimeOriginal"));
        if (jF != -1) {
        }
        Long lValueOf22 = Long.valueOf(j22);
        String strE722 = this.d.e("ImageDescription");
        Object[] objArr222 = new Object[8];
        objArr222[0] = num;
        objArr222[1] = numValueOf2;
        objArr222[2] = num2;
        objArr222[c2] = bool;
        objArr222[4] = boolValueOf2;
        objArr222[5] = location;
        objArr222[6] = lValueOf22;
        objArr222[7] = strE722;
        return String.format(locale, "Exif{width=%s, height=%s, rotation=%d, isFlippedVertically=%s, isFlippedHorizontally=%s, location=%s, timestamp=%s, description=%s}", objArr222);
    }
}

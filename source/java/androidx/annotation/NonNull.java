package androidx.annotation;

import com.github.luben.zstd.BuildConfig;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import p001kotlin.Metadata;

/* JADX WARN: Classes with same name are omitted, all sources:
  /workspace/apk_analysis/extracted/classes.dex
  /workspace/apk_analysis/extracted/classes4.dex
 */
/* JADX INFO: loaded from: /workspace/apk_analysis/extracted/classes.dex */
@Target({ElementType.METHOD, ElementType.PARAMETER, ElementType.FIELD, ElementType.LOCAL_VARIABLE, ElementType.ANNOTATION_TYPE, ElementType.PACKAGE})
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Landroidx/annotation/NonNull;", BuildConfig.FLAVOR, "annotation"}, k = 1, mv = {1, 9, 0}, xi = 48)
@Documented
@Retention(RetentionPolicy.CLASS)
public @interface NonNull {
}

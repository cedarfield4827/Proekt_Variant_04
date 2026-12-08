package org.apache.jsp.WEB_002dINF.views;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.jsp.*;

public final class schedule_jsp extends org.glassfish.wasp.runtime.HttpJspBase
    implements org.glassfish.wasp.runtime.JspSourceDependent {

  private static final JspFactory _jspxFactory = JspFactory.getDefaultFactory();

  private static java.util.List<String> _jspx_dependants;

  static {
    _jspx_dependants = new java.util.ArrayList<String>(2);
    _jspx_dependants.add("/WEB-INF/jspf/header.jspf");
    _jspx_dependants.add("/WEB-INF/jspf/footer.jspf");
  }

  private org.glassfish.wasp.runtime.TagHandlerPool _jspx_tagPool_c_forEach_var_items;
  private org.glassfish.wasp.runtime.TagHandlerPool _jspx_tagPool_c_out_value_nobody;
  private org.glassfish.wasp.runtime.TagHandlerPool _jspx_tagPool_c_if_test;

  private org.glassfish.jsp.api.ResourceInjector _jspx_resourceInjector;

  public java.util.List<String> getDependants() {
    return _jspx_dependants;
  }

  public boolean getErrorOnELNotFound() {
    return false;
  }

  public void _jspInit() {
    _jspx_tagPool_c_forEach_var_items = org.glassfish.wasp.runtime.TagHandlerPool.getTagHandlerPool(getServletConfig());
    _jspx_tagPool_c_out_value_nobody = org.glassfish.wasp.runtime.TagHandlerPool.getTagHandlerPool(getServletConfig());
    _jspx_tagPool_c_if_test = org.glassfish.wasp.runtime.TagHandlerPool.getTagHandlerPool(getServletConfig());
  }

  public void _jspDestroy() {
    _jspx_tagPool_c_forEach_var_items.release();
    _jspx_tagPool_c_out_value_nobody.release();
    _jspx_tagPool_c_if_test.release();
  }

  public void _jspService(HttpServletRequest request, HttpServletResponse response)
        throws java.io.IOException, ServletException {

    PageContext pageContext = null;
    HttpSession session = null;
    ServletContext application = null;
    ServletConfig config = null;
    JspWriter out = null;
    Object page = this;
    JspWriter _jspx_out = null;
    PageContext _jspx_page_context = null;

    try {
      response.setContentType("text/html; charset=UTF-8");
      response.setHeader("X-Powered-By", "JSP/3.0");
      pageContext = _jspxFactory.getPageContext(this, request, response,
      			null, true, 8192, true);
      _jspx_page_context = pageContext;
      application = pageContext.getServletContext();
      config = pageContext.getServletConfig();
      session = pageContext.getSession();
      out = pageContext.getOut();
      _jspx_out = out;
      _jspx_resourceInjector = (org.glassfish.jsp.api.ResourceInjector) application.getAttribute("com.sun.appserv.jsp.resource.injector");

      out.write("\n\n<!doctype html>\n<html lang=\"ru\">\n<head>\n    <meta charset=\"UTF-8\">\n    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1\">\n    <title>Отправления — железнодорожная касса</title>\n    <link rel=\"stylesheet\" href=\"");
      out.write((java.lang.String) org.glassfish.wasp.runtime.PageContextImpl.evaluateExpression("${pageContext.request.contextPath}", java.lang.String.class, (PageContext)_jspx_page_context, null));
      out.write("/desk.css\">\n</head>\n<body>\n");
      out.write("\n<header class=\"top\">\n    <div class=\"wrap top-inner\">\n        <a class=\"brand\" href=\"");
      out.write((java.lang.String) org.glassfish.wasp.runtime.PageContextImpl.evaluateExpression("${pageContext.request.contextPath}", java.lang.String.class, (PageContext)_jspx_page_context, null));
      out.write("/departures\">Железнодорожная касса</a>\n    </div>\n</header>\n");
      out.write("\n<main class=\"wrap\">\n    <div class=\"toolbar\">\n        <h1>Отправления</h1>\n        <a class=\"button\" href=\"");
      out.write((java.lang.String) org.glassfish.wasp.runtime.PageContextImpl.evaluateExpression("${pageContext.request.contextPath}", java.lang.String.class, (PageContext)_jspx_page_context, null));
      out.write("/departures?action=new\">Добавить рейс</a>\n    </div>\n    ");
      if (_jspx_meth_c_if_0(_jspx_page_context))
        return;
      out.write("\n    ");
      if (_jspx_meth_c_if_1(_jspx_page_context))
        return;
      out.write("\n\n    <div class=\"table-wrap\">\n        <table>\n            <thead>\n                <tr>\n                    <th scope=\"col\">Поезд</th><th scope=\"col\">Станция назначения</th>\n                    <th scope=\"col\">Отправление</th><th scope=\"col\">Свободные места</th>\n                    <th scope=\"col\">Цена, руб.</th><th scope=\"col\">Действие</th>\n                </tr>\n            </thead>\n            <tbody>\n                ");
      if (_jspx_meth_c_forEach_0(_jspx_page_context))
        return;
      out.write("\n                ");
      if (_jspx_meth_c_if_2(_jspx_page_context))
        return;
      out.write("\n            </tbody>\n        </table>\n    </div>\n</main>\n");
      out.write("\n<footer class=\"wrap footer\">Время отправления указано по местному времени.</footer>\n");
      out.write("\n</body>\n</html>\n");
    } catch (Throwable t) {
      if (!(t instanceof SkipPageException)){
        out = _jspx_out;
        if (out != null && out.getBufferSize() != 0)
          out.clearBuffer();
        if (_jspx_page_context != null) _jspx_page_context.handlePageException(t);
        else throw new ServletException(t);
      }
    } finally {
      _jspxFactory.releasePageContext(_jspx_page_context);
    }
  }

  private boolean _jspx_meth_c_if_0(PageContext _jspx_page_context)
          throws Throwable {
    PageContext pageContext = _jspx_page_context;
    JspWriter out = _jspx_page_context.getOut();
    //  c:if
    org.glassfish.wasp.taglibs.standard.tag.rt.core.IfTag _jspx_th_c_if_0 = (org.glassfish.wasp.taglibs.standard.tag.rt.core.IfTag) _jspx_tagPool_c_if_test.get(org.glassfish.wasp.taglibs.standard.tag.rt.core.IfTag.class);
    _jspx_th_c_if_0.setPageContext(_jspx_page_context);
    _jspx_th_c_if_0.setParent(null);
    _jspx_th_c_if_0.setTest(((java.lang.Boolean) org.glassfish.wasp.runtime.PageContextImpl.evaluateExpression("${notice eq 'added'}", boolean.class, (PageContext)_jspx_page_context, null)).booleanValue());
    int _jspx_eval_c_if_0 = _jspx_th_c_if_0.doStartTag();
    if (_jspx_eval_c_if_0 != jakarta.servlet.jsp.tagext.Tag.SKIP_BODY) {
      do {
        out.write("<p class=\"feedback\" role=\"status\">Рейс добавлен.</p>");
        int evalDoAfterBody = _jspx_th_c_if_0.doAfterBody();
        if (evalDoAfterBody != jakarta.servlet.jsp.tagext.BodyTag.EVAL_BODY_AGAIN)
          break;
      } while (true);
    }
    if (_jspx_th_c_if_0.doEndTag() == jakarta.servlet.jsp.tagext.Tag.SKIP_PAGE) {
      _jspx_tagPool_c_if_test.reuse(_jspx_th_c_if_0);
      return true;
    }
    _jspx_tagPool_c_if_test.reuse(_jspx_th_c_if_0);
    return false;
  }

  private boolean _jspx_meth_c_if_1(PageContext _jspx_page_context)
          throws Throwable {
    PageContext pageContext = _jspx_page_context;
    JspWriter out = _jspx_page_context.getOut();
    //  c:if
    org.glassfish.wasp.taglibs.standard.tag.rt.core.IfTag _jspx_th_c_if_1 = (org.glassfish.wasp.taglibs.standard.tag.rt.core.IfTag) _jspx_tagPool_c_if_test.get(org.glassfish.wasp.taglibs.standard.tag.rt.core.IfTag.class);
    _jspx_th_c_if_1.setPageContext(_jspx_page_context);
    _jspx_th_c_if_1.setParent(null);
    _jspx_th_c_if_1.setTest(((java.lang.Boolean) org.glassfish.wasp.runtime.PageContextImpl.evaluateExpression("${notice eq 'changed'}", boolean.class, (PageContext)_jspx_page_context, null)).booleanValue());
    int _jspx_eval_c_if_1 = _jspx_th_c_if_1.doStartTag();
    if (_jspx_eval_c_if_1 != jakarta.servlet.jsp.tagext.Tag.SKIP_BODY) {
      do {
        out.write("<p class=\"feedback\" role=\"status\">Карточка обновлена.</p>");
        int evalDoAfterBody = _jspx_th_c_if_1.doAfterBody();
        if (evalDoAfterBody != jakarta.servlet.jsp.tagext.BodyTag.EVAL_BODY_AGAIN)
          break;
      } while (true);
    }
    if (_jspx_th_c_if_1.doEndTag() == jakarta.servlet.jsp.tagext.Tag.SKIP_PAGE) {
      _jspx_tagPool_c_if_test.reuse(_jspx_th_c_if_1);
      return true;
    }
    _jspx_tagPool_c_if_test.reuse(_jspx_th_c_if_1);
    return false;
  }

  private boolean _jspx_meth_c_forEach_0(PageContext _jspx_page_context)
          throws Throwable {
    PageContext pageContext = _jspx_page_context;
    JspWriter out = _jspx_page_context.getOut();
    //  c:forEach
    org.glassfish.wasp.taglibs.standard.tag.rt.core.ForEachTag _jspx_th_c_forEach_0 = (org.glassfish.wasp.taglibs.standard.tag.rt.core.ForEachTag) _jspx_tagPool_c_forEach_var_items.get(org.glassfish.wasp.taglibs.standard.tag.rt.core.ForEachTag.class);
    _jspx_th_c_forEach_0.setPageContext(_jspx_page_context);
    _jspx_th_c_forEach_0.setParent(null);
    _jspx_th_c_forEach_0.setVar("trip");
    _jspx_th_c_forEach_0.setItems((java.lang.Object) org.glassfish.wasp.runtime.PageContextImpl.evaluateExpression("${departures}", java.lang.Object.class, (PageContext)_jspx_page_context, null));
    int[] _jspx_push_body_count_c_forEach_0 = new int[] { 0 };
    try {
      int _jspx_eval_c_forEach_0 = _jspx_th_c_forEach_0.doStartTag();
      if (_jspx_eval_c_forEach_0 != jakarta.servlet.jsp.tagext.Tag.SKIP_BODY) {
        do {
          out.write("\n                    <tr>\n                        <th scope=\"row\">");
          out.write((java.lang.String) org.glassfish.wasp.runtime.PageContextImpl.evaluateExpression("${trip.trainNumber}", java.lang.String.class, (PageContext)_jspx_page_context, null));
          out.write("</th>\n                        <td>");
          if (_jspx_meth_c_out_0((jakarta.servlet.jsp.tagext.JspTag) _jspx_th_c_forEach_0, _jspx_page_context, _jspx_push_body_count_c_forEach_0))
            return true;
          out.write("</td>\n                        <td>");
          out.write((java.lang.String) org.glassfish.wasp.runtime.PageContextImpl.evaluateExpression("${trip.departureClock}", java.lang.String.class, (PageContext)_jspx_page_context, null));
          out.write("</td>\n                        <td class=\"");
          out.write((java.lang.String) org.glassfish.wasp.runtime.PageContextImpl.evaluateExpression("${trip.freeSeats eq 0 ? 'sold' : ''}", java.lang.String.class, (PageContext)_jspx_page_context, null));
          out.write('"');
          out.write('>');
          out.write((java.lang.String) org.glassfish.wasp.runtime.PageContextImpl.evaluateExpression("${trip.freeSeats eq 0 ? 'Мест нет' : trip.freeSeats}", java.lang.String.class, (PageContext)_jspx_page_context, null));
          out.write("</td>\n                        <td>");
          out.write((java.lang.String) org.glassfish.wasp.runtime.PageContextImpl.evaluateExpression("${trip.fare}", java.lang.String.class, (PageContext)_jspx_page_context, null));
          out.write("</td>\n                        <td><a href=\"");
          out.write((java.lang.String) org.glassfish.wasp.runtime.PageContextImpl.evaluateExpression("${pageContext.request.contextPath}", java.lang.String.class, (PageContext)_jspx_page_context, null));
          out.write("/departures?action=edit&amp;id=");
          out.write((java.lang.String) org.glassfish.wasp.runtime.PageContextImpl.evaluateExpression("${trip.id}", java.lang.String.class, (PageContext)_jspx_page_context, null));
          out.write("\">Изменить</a></td>\n                    </tr>\n                ");
          int evalDoAfterBody = _jspx_th_c_forEach_0.doAfterBody();
          if (evalDoAfterBody != jakarta.servlet.jsp.tagext.BodyTag.EVAL_BODY_AGAIN)
            break;
        } while (true);
      }
      if (_jspx_th_c_forEach_0.doEndTag() == jakarta.servlet.jsp.tagext.Tag.SKIP_PAGE) {
        return true;
      }
    } catch (Throwable _jspx_exception) {
      while (_jspx_push_body_count_c_forEach_0[0]-- > 0)
        out = _jspx_page_context.popBody();
      _jspx_th_c_forEach_0.doCatch(_jspx_exception);
    } finally {
      _jspx_th_c_forEach_0.doFinally();
      _jspx_tagPool_c_forEach_var_items.reuse(_jspx_th_c_forEach_0);
    }
    return false;
  }

  private boolean _jspx_meth_c_out_0(jakarta.servlet.jsp.tagext.JspTag _jspx_th_c_forEach_0, PageContext _jspx_page_context, int[] _jspx_push_body_count_c_forEach_0)
          throws Throwable {
    PageContext pageContext = _jspx_page_context;
    JspWriter out = _jspx_page_context.getOut();
    //  c:out
    org.glassfish.wasp.taglibs.standard.tag.rt.core.OutTag _jspx_th_c_out_0 = (org.glassfish.wasp.taglibs.standard.tag.rt.core.OutTag) _jspx_tagPool_c_out_value_nobody.get(org.glassfish.wasp.taglibs.standard.tag.rt.core.OutTag.class);
    _jspx_th_c_out_0.setPageContext(_jspx_page_context);
    _jspx_th_c_out_0.setParent((jakarta.servlet.jsp.tagext.Tag) _jspx_th_c_forEach_0);
    _jspx_th_c_out_0.setValue((java.lang.Object) org.glassfish.wasp.runtime.PageContextImpl.evaluateExpression("${trip.destination}", java.lang.Object.class, (PageContext)_jspx_page_context, null));
    int _jspx_eval_c_out_0 = _jspx_th_c_out_0.doStartTag();
    if (_jspx_th_c_out_0.doEndTag() == jakarta.servlet.jsp.tagext.Tag.SKIP_PAGE) {
      _jspx_tagPool_c_out_value_nobody.reuse(_jspx_th_c_out_0);
      return true;
    }
    _jspx_tagPool_c_out_value_nobody.reuse(_jspx_th_c_out_0);
    return false;
  }

  private boolean _jspx_meth_c_if_2(PageContext _jspx_page_context)
          throws Throwable {
    PageContext pageContext = _jspx_page_context;
    JspWriter out = _jspx_page_context.getOut();
    //  c:if
    org.glassfish.wasp.taglibs.standard.tag.rt.core.IfTag _jspx_th_c_if_2 = (org.glassfish.wasp.taglibs.standard.tag.rt.core.IfTag) _jspx_tagPool_c_if_test.get(org.glassfish.wasp.taglibs.standard.tag.rt.core.IfTag.class);
    _jspx_th_c_if_2.setPageContext(_jspx_page_context);
    _jspx_th_c_if_2.setParent(null);
    _jspx_th_c_if_2.setTest(((java.lang.Boolean) org.glassfish.wasp.runtime.PageContextImpl.evaluateExpression("${empty departures}", boolean.class, (PageContext)_jspx_page_context, null)).booleanValue());
    int _jspx_eval_c_if_2 = _jspx_th_c_if_2.doStartTag();
    if (_jspx_eval_c_if_2 != jakarta.servlet.jsp.tagext.Tag.SKIP_BODY) {
      do {
        out.write("\n                    <tr><td colspan=\"6\">В расписании пока нет рейсов.</td></tr>\n                ");
        int evalDoAfterBody = _jspx_th_c_if_2.doAfterBody();
        if (evalDoAfterBody != jakarta.servlet.jsp.tagext.BodyTag.EVAL_BODY_AGAIN)
          break;
      } while (true);
    }
    if (_jspx_th_c_if_2.doEndTag() == jakarta.servlet.jsp.tagext.Tag.SKIP_PAGE) {
      _jspx_tagPool_c_if_test.reuse(_jspx_th_c_if_2);
      return true;
    }
    _jspx_tagPool_c_if_test.reuse(_jspx_th_c_if_2);
    return false;
  }
}

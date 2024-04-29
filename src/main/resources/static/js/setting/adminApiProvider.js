const adminApiProvider = {
  /** @async
   * @return {Promise<Category[]>}
   * */
  getQuizCategoryList: async () =>
    await BasicApiProvider({
      method: "get",
      endPoint: "/category/list/OXQUIZ",
    }),

  saveCategoryList: async (body) =>
    await BasicApiProvider({
      method: "POST",
      endPoint: "/category/store",
      body: body,
    }),
  addQuiz: async (body) =>
    await BasicApiProvider({
      method: "POST",
      endPoint: "/admin/quiz/add",
      body: body,
    }),
  getList: async () =>
    await BasicApiProvider({
      method: "GET",
      endPoint: "/admin/quiz/list",
    }),
  deleteQuiz: async (id) =>
    await BasicApiProvider({
      method: "DELETE",
      endPoint: "/admin/quiz/delete/" + id,
    }),
  getQuizList: async (categoryName) =>
    await BasicApiProvider({
      method: "GET",
      endPoint: `/quiz/list?category=${categoryName}`,
    }),
  saveQuizOrder: async (body) =>
    await BasicApiProvider({
      method: "PATCH",
      endPoint: "/admin/quiz/order",
      body: body,
    }),

  addBoard: async (body) =>
    await BasicApiProvider({
      method: "POST",
      endPoint: "/board/add",
      body: body,
    }),
  getBoardCategoryList: async () =>
    await BasicApiProvider({
      method: "get",
      endPoint: "/category/list/BOARD",
    }),
  getKeywordsByCategory: async (category) =>
    await BasicApiProvider({
      method: "get",
      endPoint: `/board/${category}`,
    }),
  saveBoard: async (body) =>
    await BasicApiProvider({
      method: "POST",
      endPoint: "/board",
      body: body,
    }),
  getBoardList: async (body) =>
    await BasicApiProvider({
      method: "GET",
      endPoint: "/board/list",
      body: body,
    }),

  getQrcode: async () =>
    await BasicApiProvider({
      method: "GET",
      endPoint: "/qrcode",
    }),
  saveCanvasAnswer: async (qrcode, body) =>
    await BasicApiProvider({
      method: "POST",
      endPoint: `/answer/add/${qrcode}`,
      body: body,
    }),
  getCanvasAnswer: async (qrcode) =>
    await BasicApiProvider({
      method: "GET",
      endPoint: `/answer/list/${qrcode}`,
    }),
};

const BasicApiProvider = async ({
  method,
  endPoint,
  body = "",
  header = "",
}) => {
  let ajaxConfig = {
    method: method,
    headers: {
      "Content-Type": "application/json",
      ...header,
    },
  };

  if (method.toUpperCase() !== "GET") ajaxConfig.body = JSON.stringify(body);

  let response = await fetch(`${apiProperty.apiHost}${endPoint}`, ajaxConfig);
  console.log(response);
  return await response.json();
};

/**
 * @typedef Category
 * @property {String} categoryName
 * @property {String} categoryId
 */
